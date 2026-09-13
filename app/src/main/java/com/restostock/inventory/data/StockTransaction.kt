package com.restostock.inventory.data

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

object TransactionType {
    const val DISPATCH = "DISPATCH" // stock sent out for cooking
    const val ARRIVAL = "ARRIVAL"   // new stock received from supplier
}

/**
 * A single stock movement (either a dispatch to the kitchen or a new
 * arrival from a supplier). itemName/unit are stored directly (denormalized)
 * so history still reads correctly even if an item is later renamed or removed.
 */
@Entity(
    tableName = "transactions",
    foreignKeys = [
        ForeignKey(
            entity = InventoryItem::class,
            parentColumns = ["id"],
            childColumns = ["itemId"],
            onDelete = ForeignKey.SET_NULL
        )
    ],
    indices = [Index("itemId")]
)
data class StockTransaction(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val itemId: Long?,
    val itemName: String,
    val type: String, // TransactionType.DISPATCH or TransactionType.ARRIVAL
    val quantity: Double,
    val unit: String,
    val timestamp: Long,
    val notes: String = ""
)
