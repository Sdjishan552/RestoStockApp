package com.restostock.inventory.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenu
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.restostock.inventory.data.InventoryItem
import com.restostock.inventory.viewmodel.InventoryViewModel
import com.restostock.inventory.viewmodel.trimZeros

@Composable
fun DispatchScreen(viewModel: InventoryViewModel) {
    StockMovementScreen(
        viewModel = viewModel,
        screenTitle = "Record dispatch to kitchen",
        actionLabel = "Record Dispatch",
        onSubmit = { item, qty, notes -> viewModel.recordDispatch(item, qty, notes) }
    )
}

@Composable
fun ArrivalScreen(viewModel: InventoryViewModel) {
    StockMovementScreen(
        viewModel = viewModel,
        screenTitle = "Record new stock arrival",
        actionLabel = "Record Arrival",
        onSubmit = { item, qty, notes -> viewModel.recordArrival(item, qty, notes) }
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun StockMovementScreen(
    viewModel: InventoryViewModel,
    screenTitle: String,
    actionLabel: String,
    onSubmit: (InventoryItem, Double, String) -> Unit
) {
    val items by viewModel.items.collectAsState()
    var expanded by remember { mutableStateOf(false) }
    var selectedItem by remember { mutableStateOf<InventoryItem?>(null) }
    var quantityText by rememberSaveable { mutableStateOf("") }
    var notes by rememberSaveable { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {
        Text(screenTitle, style = MaterialTheme.typography.titleLarge)
        Spacer(modifier = Modifier.height(16.dp))

        if (items.isEmpty()) {
            Text(
                "Add items on the Stock tab first, then come back here to record movements.",
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            return@Column
        }

        ExposedDropdownMenuBox(expanded = expanded, onExpandedChange = { expanded = it }) {
            OutlinedTextField(
                value = selectedItem?.name ?: "",
                onValueChange = {},
                readOnly = true,
                label = { Text("Select item") },
                trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded) },
                modifier = Modifier.fillMaxWidth().menuAnchor()
            )
            ExposedDropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
                items.forEach { item ->
                    DropdownMenuItem(
                        text = { Text("${item.name} (${item.currentStock.trimZeros()} ${item.unit} left)") },
                        onClick = { selectedItem = item; expanded = false }
                    )
                }
            }
        }

        selectedItem?.let { item ->
            Spacer(modifier = Modifier.height(8.dp))
            Card(modifier = Modifier.fillMaxWidth()) {
                Text(
                    "Current stock: ${item.currentStock.trimZeros()} ${item.unit}",
                    modifier = Modifier.padding(12.dp),
                    fontWeight = FontWeight.Medium
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))
        OutlinedTextField(
            value = quantityText,
            onValueChange = { quantityText = it.filter { c -> c.isDigit() || c == '.' } },
            label = { Text("Quantity${selectedItem?.let { " (${it.unit})" } ?: ""}") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(8.dp))
        OutlinedTextField(
            value = notes,
            onValueChange = { notes = it },
            label = { Text("Notes (optional)") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(20.dp))
        Button(
            onClick = {
                val item = selectedItem ?: return@Button
                val qty = quantityText.toDoubleOrNull() ?: 0.0
                onSubmit(item, qty, notes)
                quantityText = ""
                notes = ""
            },
            modifier = Modifier.fillMaxWidth(),
            enabled = selectedItem != null && quantityText.isNotBlank()
        ) {
            Text(actionLabel)
        }
    }
}
