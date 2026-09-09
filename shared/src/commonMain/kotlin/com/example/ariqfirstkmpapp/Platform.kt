package com.example.ariqfirstkmpapp

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform