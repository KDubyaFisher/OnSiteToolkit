package com.koltfisher.onsitetoolkit.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun CalculatorScreen() {
    var ipAddress by remember { mutableStateOf("") }
    var cidrText by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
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
            Button(onClick = { }) {
                Text("Calculate")
            }

            OutlinedButton(
                onClick = {
                    ipAddress = ""
                    cidrText = ""
                }
            ) {
                Text("Clear")
            }
        }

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
                Text("Results will appear here")
            }
        }
    }
}