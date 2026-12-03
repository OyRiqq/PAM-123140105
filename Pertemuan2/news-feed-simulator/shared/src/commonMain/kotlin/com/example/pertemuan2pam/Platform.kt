package com.example.pertemuan2pam

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform