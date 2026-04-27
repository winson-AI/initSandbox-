package com.example.initsandbox

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform