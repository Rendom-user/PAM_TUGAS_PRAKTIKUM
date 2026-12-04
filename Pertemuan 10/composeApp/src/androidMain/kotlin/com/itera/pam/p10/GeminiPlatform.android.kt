package com.itera.pam.p10

import com.itera.pam.p10.BuildConfig
import io.ktor.client.HttpClient
import io.ktor.client.engine.android.Android

actual fun buatClientGemini(): HttpClient = HttpClient(Android)
actual fun bacaKunciGemini(): String = BuildConfig.GEMINI_API_KEY
