package com.itera.pam.p10

import io.ktor.client.HttpClient

expect fun buatClientGemini(): HttpClient
expect fun bacaKunciGemini(): String
