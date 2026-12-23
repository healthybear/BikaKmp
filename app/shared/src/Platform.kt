package com.healthybear.bika

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform
