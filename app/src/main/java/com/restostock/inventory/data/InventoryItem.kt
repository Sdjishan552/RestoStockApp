package com.restostock.inventory.data

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * One raw material / ingredient kept in the restaurant's inventory.
 * currentStock is always kept up to date whenever a Dispatch or Arrival
 * transaction is recorded (see InventoryRepository).
 */
@Entity(tableName = "items")
data class InventoryItem(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val name: String,
    val category: String,
    val unit: String,          // e.g. kg, g, litre, ml, pcs, packet
    val currentStock: Double,
    val minStockAlert: Double = 0.0 // show a low-stock warning below this level
)
