package com.koltfisher.onsitetoolkit.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.Checkbox
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.koltfisher.onsitetoolkit.data.troubleshootingChecklists
import com.koltfisher.onsitetoolkit.model.ChecklistCategory

@Composable
fun ChecklistsScreen() {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text(
                    text = "Troubleshooting Checklists",
                    style = MaterialTheme.typography.headlineSmall
                )
                Text(
                    text = "Step-by-step troubleshooting references for common onsite issues",
                    style = MaterialTheme.typography.bodyMedium
                )
            }
        }

        items(troubleshootingChecklists) { checklist ->
            ChecklistCard(checklist)
        }
    }
}

@Composable
private fun ChecklistCard(checklist: ChecklistCategory) {
    var expanded by remember { mutableStateOf(false) }

    Card(
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text(
                text = checklist.title,
                style = MaterialTheme.typography.titleMedium
            )

            Spacer(modifier = Modifier.height(8.dp))

            OutlinedButton(
                onClick = { expanded = !expanded }
            ) {
                Text(if (expanded) "Hide Steps" else "Show Steps")
            }

            if (expanded) {
                Spacer(modifier = Modifier.height(12.dp))

                checklist.steps.forEach { step ->
                    var checked by remember(step) { mutableStateOf(false) }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Checkbox(
                            checked = checked,
                            onCheckedChange = { checked = it }
                        )

                        Text(
                            text = step,
                            modifier = Modifier.weight(1f)
                        )
                    }
                }
            }
        }
    }
}