package com.itera.pam.p8

import androidx.compose.runtime.Composable

expect fun getPlatformName(): String
expect fun vibrate()
expect fun hasCameraPermission(): Boolean
@Composable expect fun TombolFoto()


