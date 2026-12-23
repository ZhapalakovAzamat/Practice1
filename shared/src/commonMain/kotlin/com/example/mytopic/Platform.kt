package com.example.mytopic

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform
