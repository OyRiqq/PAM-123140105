package com.example.pertemuan3pam

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform