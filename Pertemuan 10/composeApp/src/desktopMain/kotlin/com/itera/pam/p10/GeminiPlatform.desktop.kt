package com.itera.pam.p10

import io.ktor.client.HttpClient
import io.ktor.client.engine.cio.CIO

actual fun buatClientGemini(): HttpClient = HttpClient(CIO)
actual fun bacaKunciGemini(): String = System.getenv("GEMINI_API_KEY").orEmpty()
