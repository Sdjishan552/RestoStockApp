package com.restostock.inventory

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import com.restostock.inventory.data.AppDatabase
import com.restostock.inventory.data.InventoryRepository
import com.restostock.inventory.ui.AppNavHost
import com.restostock.inventory.ui.theme.RestoStockTheme
import com.restostock.inventory.viewmodel.InventoryViewModel
import com.restostock.inventory.viewmodel.InventoryViewModelFactory

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Real on-device database — see AppDatabase.kt
        val database = AppDatabase.getInstance(applicationContext)
        val repository = InventoryRepository(database.inventoryDao())
        val viewModelFactory = InventoryViewModelFactory(repository)

        setContent {
            RestoStockTheme {
                Surface(modifier = Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
                    val viewModel: InventoryViewModel = viewModel(factory = viewModelFactory)
                    AppNavHost(viewModel)
                }
            }
        }
    }
}
