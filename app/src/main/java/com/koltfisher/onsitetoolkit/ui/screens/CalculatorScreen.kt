package com.koltfisher.onsitetoolkit.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.koltfisher.onsitetoolkit.model.SubnetResult
import com.koltfisher.onsitetoolkit.util.NetworkUtils

@Composable
fun CalculatorScreen() {
    var ipAddress by remember { mutableStateOf("") }
    var cidrText by remember { mutableStateOf("") }
    var result by remember { mutableStateOf<SubnetResult?>(null) }
    var errorMessage by remember { mutableStateOf<String?>(null) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            text = "CIDR Calculator",
            style = MaterialTheme.typography.headlineSmall
        )

        Text(
            text = "Quick IPv4 subnet calculations for field work",
            style = MaterialTheme.typography.bodyMedium
        )

        OutlinedTextField(
            value = ipAddress,
            onValueChange = { ipAddress = it },
            label = { Text("IPv4 Address") },
            placeholder = { Text("192.168.1.10") },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = cidrText,
            onValueChange = { cidrText = it },
            label = { Text("CIDR Prefix") },
            placeholder = { Text("24") },
            modifier = Modifier.fillMaxWidth()
        )

        Row(
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Button(
                onClick = {
                    try {
                        val cidr = cidrText.toInt()
                        result = NetworkUtils.calculateSubnet(ipAddress.trim(), cidr)
                        errorMessage = null
                    } catch (e: Exception) {
                        result = null
                        errorMessage = e.message ?: "Invalid input."
                    }
                }
            ) {
                Text("Calculate")
            }

            OutlinedButton(
                onClick = {
                    ipAddress = ""
                    cidrText = ""
                    result = null
                    errorMessage = null
                }
            ) {
                Text("Clear")
            }
        }

        errorMessage?.let {
            Text(
                text = it,
                color = MaterialTheme.colorScheme.error
            )
        }

        result?.let {
            ResultCard(it)
        }
    }
}

@Composable
private fun ResultCard(result: SubnetResult) {
    Card(
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Text(
                text = "Results",
                style = MaterialTheme.typography.titleMedium
            )
            Text("IP Address: ${result.ipAddress}/${result.cidr}")
            Text("Subnet Mask: ${result.subnetMask}")
            Text("Network Address: ${result.networkAddress}")
            Text("Broadcast Address: ${result.broadcastAddress}")
            Text("First Usable: ${result.firstUsable}")
            Text("Last Usable: ${result.lastUsable}")
            Text("Total Addresses: ${result.totalHosts}")
            Text("Usable Hosts: ${result.usableHosts}")
        }
    }
}