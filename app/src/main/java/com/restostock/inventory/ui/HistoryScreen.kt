package com.restostock.inventory.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowDownward
import androidx.compose.material.icons.filled.ArrowUpward
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.restostock.inventory.data.StockTransaction
import com.restostock.inventory.data.TransactionType
import com.restostock.inventory.ui.theme.GreenPrimary
import com.restostock.inventory.ui.theme.RedDanger
import com.restostock.inventory.viewmodel.InventoryViewModel
import com.restostock.inventory.viewmodel.trimZeros
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
fun HistoryScreen(viewModel: InventoryViewModel) {
    val transactions by viewModel.transactions.collectAsState()

    if (transactions.isEmpty()) {
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            Text("No stock movements recorded yet.", color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
        return
    }

    LazyColumn(
        contentPadding = PaddingValues(12.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp),
        modifier = Modifier.fillMaxSize()
    ) {
        items(transactions, key = { it.id }) { txn ->
            TransactionRow(txn)
        }
    }
}

private val dateFormat = SimpleDateFormat("dd MMM yyyy, hh:mm a", Locale.getDefault())

@Composable
private fun TransactionRow(txn: StockTransaction) {
    val isDispatch = txn.type == TransactionType.DISPATCH
    val color = if (isDispatch) RedDanger else GreenPrimary
    val icon = if (isDispatch) Icons.Filled.ArrowUpward else Icons.Filled.ArrowDownward
    val verb = if (isDispatch) "Dispatched" else "Received"

    Card(modifier = Modifier.fillMaxWidth()) {
        Row(modifier = Modifier.fillMaxWidth().padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
            Icon(icon, contentDescription = verb, tint = color)
            Column(modifier = Modifier.padding(start = 12.dp).weight(1f)) {
                Text("$verb ${txn.quantity.trimZeros()} ${txn.unit} — ${txn.itemName}", style = MaterialTheme.typography.bodyLarge)
                Text(dateFormat.format(Date(txn.timestamp)), style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                if (txn.notes.isNotBlank()) {
                    Text(txn.notes, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
            }
        }
    }
}
