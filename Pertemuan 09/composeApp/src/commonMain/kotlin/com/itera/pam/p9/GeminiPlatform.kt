package com.itera.pam.p9

import io.ktor.client.HttpClient

expect fun buatClientGemini(): HttpClient
expect fun bacaKunciGemini(): String
