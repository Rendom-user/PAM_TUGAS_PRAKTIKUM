package com.itera.pam.p10

import io.ktor.client.HttpClient
import io.ktor.client.engine.darwin.Darwin

actual fun buatClientGemini(): HttpClient = HttpClient(Darwin)
actual fun bacaKunciGemini(): String = ""
