package dev.nurhidayat.drago

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform