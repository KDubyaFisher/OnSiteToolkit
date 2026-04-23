package com.koltfisher.onsitetoolkit.model

data class SubnetResult(
    val ipAddress: String,
    val cidr: Int,
    val subnetMask: String,
    val networkAddress: String,
    val broadcastAddress: String,
    val firstUsable: String,
    val lastUsable: String,
    val totalHosts: Int,
    val usableHosts: Int
)