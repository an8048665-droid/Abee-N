package com.example.data.security

import android.util.Log
import java.security.MessageDigest
import javax.crypto.Mac
import javax.crypto.spec.SecretKeySpec

object WebhookVerificationHelper {
    private const val TAG = "WebhookVerification"
    
    // Default secret key used for signing webhooks (Stripe / Gateway side)
    const val WEBHOOK_SECRET = "whsec_aistudio_video_reel_studio_secret_2026"

    /**
     * Compute SHA256 HMAC.
     */
    fun hmacSha256(data: String, key: String): String {
        return try {
            val sha256HMAC = Mac.getInstance("HmacSHA256")
            val secretKey = SecretKeySpec(key.toByteArray(Charsets.UTF_8), "HmacSHA256")
            sha256HMAC.init(secretKey)
            val bytes = sha256HMAC.doFinal(data.toByteArray(Charsets.UTF_8))
            bytes.joinToString("") { String.format("%02x", it) }
        } catch (e: Exception) {
            Log.e(TAG, "Error generating HMAC", e)
            ""
        }
    }

    /**
     * Helper to generate a Stripe-like signature header `t=1779796846,v1=hash`
     */
    fun generateSignatureHeader(payload: String, timestamp: Long, secret: String = WEBHOOK_SECRET): String {
        val message = "$timestamp.$payload"
        val expectedSignature = hmacSha256(message, secret)
        return "t=$timestamp,v1=$expectedSignature"
    }

    /**
     * Simulates secure processing of incoming payments securely on backend/applet webhook handler.
     * Checks signature header, parses the signature tag and timestamp, verifies dynamic hash, and checks for replay window.
     * Returns true if signature is verified and valid.
     */
    fun verifyWebhookSignature(
        payload: String,
        signatureHeader: String,
        secret: String = WEBHOOK_SECRET,
        toleranceMs: Long = 300000L // 5 minutes tolerance
    ): Boolean {
        try {
            if (signatureHeader.isBlank()) {
                Log.e(TAG, "Signature header is blank")
                return false
            }

            // Parse t=timestamp,v1=signature
            var timestamp: Long = 0
            var v1Signature = ""
            val parts = signatureHeader.split(",")
            for (part in parts) {
                val kv = part.split("=")
                if (kv.size == 2) {
                    when (kv[0].trim()) {
                        "t" -> timestamp = kv[1].trim().toLongOrNull() ?: 0
                        "v1" -> v1Signature = kv[1].trim()
                    }
                }
            }

            if (timestamp == 0L || v1Signature.isBlank()) {
                Log.e(TAG, "Failed to parse signature header sections")
                return false
            }

            // Check timing tolerance (prevent replay attacks)
            val currentTime = System.currentTimeMillis()
            val timeDiff = Math.abs(currentTime - timestamp)
            if (timeDiff > toleranceMs) {
                Log.e(TAG, "Payment checkout replay check failed: Signature expired. Diff: $timeDiff ms")
                return false
            }

            // Compute expected signature: HmacSHA256("<timestamp>.<payload>", secret)
            val signedPayload = "$timestamp.$payload"
            val computedSignature = hmacSha256(signedPayload, secret)

            val matches = MessageDigest.isEqual(
                computedSignature.toByteArray(Charsets.UTF_8),
                v1Signature.toByteArray(Charsets.UTF_8)
            )

            if (!matches) {
                Log.e(TAG, "Signature mismatch! Real payload doesn't correspond to signature.")
                Log.d(TAG, "Computed: $computedSignature")
                Log.d(TAG, "Provided: $v1Signature")
            }

            return matches
        } catch (e: Exception) {
            Log.e(TAG, "Unexpected exception during signature verification", e)
            return false
        }
    }
}
