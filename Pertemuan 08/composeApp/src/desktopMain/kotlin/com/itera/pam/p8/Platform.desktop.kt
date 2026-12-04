package com.itera.pam.p8

actual fun getPlatformName(): String = "Desktop JVM ${System.getProperty("java.version")}"
actual fun vibrate() { println("Desktop tidak mendukung getar; no-op.") }
actual fun hasCameraPermission(): Boolean = true


