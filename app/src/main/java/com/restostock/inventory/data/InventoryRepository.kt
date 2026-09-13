package com.restostock.inventory.data

import kotlinx.coroutines.flow.Flow

class InventoryRepository(private val dao: InventoryDao) {

    val allItems: Flow<List<InventoryItem>> = dao.getAllItems()
    val allTransactions: Flow<List<StockTransaction>> = dao.getAllTransactions()

    suspend fun addItem(item: InventoryItem) = dao.insertItem(item)

    suspend fun updateItem(item: InventoryItem) = dao.updateItem(item)

    suspend fun deleteItem(item: InventoryItem) = dao.deleteItem(item)

    fun transactionsForItem(itemId: Long): Flow<List<StockTransaction>> =
        dao.getTransactionsForItem(itemId)

    /** Stock going OUT to the kitchen for cooking. */
    suspend fun recordDispatch(item: InventoryItem, quantity: Double, notes: String): Result<Unit> {
        if (quantity <= 0.0) {
            return Result.failure(IllegalArgumentException("Enter a quantity greater than zero"))
        }
        if (quantity > item.currentStock) {
            return Result.failure(
                IllegalArgumentException("Only ${item.currentStock} ${item.unit} of ${item.name} left in stock")
            )
        }
        val updatedItem = item.copy(currentStock = item.currentStock - quantity)
        val txn = StockTransaction(
            itemId = item.id,
            itemName = item.name,
            type = TransactionType.DISPATCH,
            quantity = quantity,
            unit = item.unit,
            timestamp = System.currentTimeMillis(),
            notes = notes
        )
        dao.recordTransactionAndUpdateStock(updatedItem, txn)
        return Result.success(Unit)
    }

    /** New stock coming IN from a supplier. */
    suspend fun recordArrival(item: InventoryItem, quantity: Double, notes: String): Result<Unit> {
        if (quantity <= 0.0) {
            return Result.failure(IllegalArgumentException("Enter a quantity greater than zero"))
        }
        val updatedItem = item.copy(currentStock = item.currentStock + quantity)
        val txn = StockTransaction(
            itemId = item.id,
            itemName = item.name,
            type = TransactionType.ARRIVAL,
            quantity = quantity,
            unit = item.unit,
            timestamp = System.currentTimeMillis(),
            notes = notes
        )
        dao.recordTransactionAndUpdateStock(updatedItem, txn)
        return Result.success(Unit)
    }
}
