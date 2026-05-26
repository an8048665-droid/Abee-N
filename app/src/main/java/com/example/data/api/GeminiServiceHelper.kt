package com.example.data.api

import android.util.Log
import com.example.BuildConfig
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

object GeminiServiceHelper {
    private const val TAG = "GeminiServiceHelper"

    // Retrieve API key. If empty, logs warning.
    private fun getApiKey(): String {
        return BuildConfig.GEMINI_API_KEY
    }

    suspend fun generatePrompt(userBrief: String): String = withContext(Dispatchers.IO) {
        val apiKey = getApiKey()
        if (apiKey.isEmpty() || apiKey == "MY_GEMINI_API_KEY") {
            Log.w(TAG, "API Key is missing or default placeholder value.")
            return@withContext "Futuristic cinematic movie scene: $userBrief, captured with deep blue and hyper-purple neon lighting, volumetric atmosphere, unreal engine render quality, detailed, ultra HD."
        }

        val prompt = """
            You are a professional Creative Video Director for CapCut, InVideo, and Canva. 
            The user wants to generate a short reel or short-form video based on this simple brief: "$userBrief".
            Generate a highly descriptive, cinematic, and detailed visual prompt (max 30 words) that can be sent to video AI models like Sora, Veo or Runway Gen-3 to generate a masterpiece. Keep it highly visual, atmospheric, and action-oriented.
        """.trimIndent()

        val request = GenerateContentRequest(
            contents = listOf(
                Content(parts = listOf(Part(text = prompt)))
            ),
            generationConfig = GenerationConfig(temperature = 0.7f, maxOutputTokens = 100)
        )

        try {
            val response = RetrofitClient.service.generateContent(apiKey, request)
            response.candidates?.firstOrNull()?.content?.parts?.firstOrNull()?.text?.trim()
                ?: "Cinematic high-fidelity scene of $userBrief with futuristic studio lights, highly detailed, 4k resolution rendering."
        } catch (e: Exception) {
            Log.e(TAG, "Error calling generatePrompt", e)
            "Cinematic master plan of: $userBrief with premium golden hour illumination, fast camera movement, hyper realistic texture."
        }
    }

    suspend fun generateSubtitles(visualPrompt: String): String = withContext(Dispatchers.IO) {
        val apiKey = getApiKey()
        if (apiKey.isEmpty() || apiKey == "MY_GEMINI_API_KEY") {
            return@withContext "Voice Script:\nEnglish: Explore the neon horizons of tomorrow where technology meets dreams.\nUrdu: مستقبل کے نئے افق جہاں ٹیکنالوجی خوابوں سے ملتی ہے۔"
        }

        val prompt = """
            Create a catchy, emotional 2-line voiceover/subtitle script for a short video designed for Reels/TikTok based on this visual concept: "$visualPrompt".
            Format your response exactly as:
            English: [Enter English line here with emoji]
            Urdu: [Enter deep Urdu translate/transliterated vocal script here]
        """.trimIndent()

        val request = GenerateContentRequest(
            contents = listOf(
                Content(parts = listOf(Part(text = prompt)))
            ),
            generationConfig = GenerationConfig(temperature = 0.8f, maxOutputTokens = 150)
        )

        try {
            val response = RetrofitClient.service.generateContent(apiKey, request)
            response.candidates?.firstOrNull()?.content?.parts?.firstOrNull()?.text?.trim()
                ?: "English: Experience the breath of the future today.\nUrdu: مستقبل کے جادو کو آج ہی جیو۔"
        } catch (e: Exception) {
            Log.e(TAG, "Error calling generateSubtitles", e)
            "English: Discover a world beyond pure imagination.\nUrdu: تخیل سے پرے ایک نئی دنیا دریافت کریں۔"
        }
    }

    suspend fun generateViralHashtags(userBrief: String): String = withContext(Dispatchers.IO) {
        val apiKey = getApiKey()
        if (apiKey.isEmpty() || apiKey == "MY_GEMINI_API_KEY") {
            return@withContext "#viralreels #aiart #shorts #trending #aivideo #tiktokviral #reelstudio"
        }

        val prompt = """
            Generate exactly 6 trending, viral hashtags for Facebook Reels, YouTube Shorts, and TikTok for a video about: "$userBrief". Include popular tags like #aivideogenerator, #viralreels, #trending, and specific niche tags. Separate them only with single spaces.
        """.trimIndent()

        val request = GenerateContentRequest(
            contents = listOf(
                Content(parts = listOf(Part(text = prompt)))
            ),
            generationConfig = GenerationConfig(temperature = 0.6f, maxOutputTokens = 50)
        )

        try {
            val response = RetrofitClient.service.generateContent(apiKey, request)
            response.candidates?.firstOrNull()?.content?.parts?.firstOrNull()?.text?.trim()
                ?: "#aivideogenerator #viralreels #foryou #aiart #trendingshorts #videofast"
        } catch (e: Exception) {
            Log.e(TAG, "Error calling generateViralHashtags", e)
            "#aivideo #aireels #tiktok #shorts #vfx #digitaldirector"
        }
    }
}
