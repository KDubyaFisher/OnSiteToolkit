package com.koltfisher.onsitetoolkit.util

import com.koltfisher.onsitetoolkit.model.SubnetResult
import kotlin.math.pow

object NetworkUtils {

    /**
     * Calculates subnet information for a given IPv4 address and CIDR prefix.
     */
    fun calculateSubnet(ipAddress: String, cidr: Int): SubnetResult {
        require(isValidIpv4(ipAddress)) { "Invalid IPv4 address." }
        require(cidr in 0..32) { "CIDR must be between 0 and 32." }

        val ipInt = ipv4ToInt(ipAddress)
        val maskInt = if (cidr == 0) 0 else (-1 shl (32 - cidr))
        val networkInt = ipInt and maskInt
        val broadcastInt = networkInt or maskInt.inv()

        val totalAddresses = 2.0.pow(32 - cidr).toInt()
        val usableHosts = when {
            cidr == 32 -> 1
            cidr == 31 -> 2
            else -> totalAddresses - 2
        }

        val firstUsable = when {
            cidr >= 31 -> networkInt
            else -> networkInt + 1
        }

        val lastUsable = when {
            cidr >= 31 -> broadcastInt
            else -> broadcastInt - 1
        }

        return SubnetResult(
            ipAddress = ipAddress,
            cidr = cidr,
            subnetMask = intToIpv4(maskInt),
            networkAddress = intToIpv4(networkInt),
            broadcastAddress = intToIpv4(broadcastInt),
            firstUsable = intToIpv4(firstUsable),
            lastUsable = intToIpv4(lastUsable),
            totalHosts = totalAddresses,
            usableHosts = usableHosts
        )
    }

    /**
     * Validates a dotted IPv4 address.
     */
    private fun isValidIpv4(ip: String): Boolean {
        val parts = ip.split(".")
        if (parts.size != 4) return false

        return parts.all { part ->
            part.toIntOrNull()?.let { it in 0..255 } == true
        }
    }

    /**
     * Converts IPv4 string to Int.
     */
    private fun ipv4ToInt(ip: String): Int {
        val parts = ip.split(".").map { it.toInt() }

        return (parts[0] shl 24) or
                (parts[1] shl 16) or
                (parts[2] shl 8) or
                parts[3]
    }

    /**
     * Converts Int to dotted IPv4 string.
     */
    private fun intToIpv4(value: Int): String {
        return listOf(
            (value ushr 24) and 0xFF,
            (value ushr 16) and 0xFF,
            (value ushr 8) and 0xFF,
            value and 0xFF
        ).joinToString(".")
    }
}