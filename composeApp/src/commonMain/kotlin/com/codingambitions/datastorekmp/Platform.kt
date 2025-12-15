package com.codingambitions.datastorekmp

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform