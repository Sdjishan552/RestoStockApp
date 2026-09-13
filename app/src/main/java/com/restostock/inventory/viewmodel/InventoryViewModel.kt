package com.restostock.inventory.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.restostock.inventory.data.InventoryItem
import com.restostock.inventory.data.InventoryRepository
import com.restostock.inventory.data.StockTransaction
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class InventoryViewModel(private val repository: InventoryRepository) : ViewModel() {

    val items: StateFlow<List<InventoryItem>> = repository.allItems.stateIn(
        viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList()
    )

    val transactions: StateFlow<List<StockTransaction>> = repository.allTransactions.stateIn(
        viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList()
    )

    private val _message = MutableStateFlow<String?>(null)
    val message: StateFlow<String?> = _message

    fun clearMessage() {
        _message.value = null
    }

    fun addItem(name: String, category: String, unit: String, initialStock: Double, minAlert: Double) {
        if (name.isBlank()) {
            _message.value = "Item name cannot be empty"
            return
        }
        viewModelScope.launch {
            repository.addItem(
                InventoryItem(
                    name = name.trim(),
                    category = category,
                    unit = unit,
                    currentStock = initialStock,
                    minStockAlert = minAlert
                )
            )
            _message.value = "$name added to inventory"
        }
    }

    fun deleteItem(item: InventoryItem) {
        viewModelScope.launch {
            repository.deleteItem(item)
            _message.value = "${item.name} removed"
        }
    }

    fun recordDispatch(item: InventoryItem, quantity: Double, notes: String) {
        viewModelScope.launch {
            val result = repository.recordDispatch(item, quantity, notes)
            _message.value = result.fold(
                onSuccess = { "Dispatched ${quantity.trimZeros()} ${item.unit} of ${item.name}" },
                onFailure = { it.message ?: "Could not record dispatch" }
            )
        }
    }

    fun recordArrival(item: InventoryItem, quantity: Double, notes: String) {
        viewModelScope.launch {
            val result = repository.recordArrival(item, quantity, notes)
            _message.value = result.fold(
                onSuccess = { "Received ${quantity.trimZeros()} ${item.unit} of ${item.name}" },
                onFailure = { it.message ?: "Could not record arrival" }
            )
        }
    }
}

fun Double.trimZeros(): String =
    if (this == this.toLong().toDouble()) this.toLong().toString() else this.toString()

class InventoryViewModelFactory(private val repository: InventoryRepository) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        @Suppress("UNCHECKED_CAST")
        return InventoryViewModel(repository) as T
    }
}
