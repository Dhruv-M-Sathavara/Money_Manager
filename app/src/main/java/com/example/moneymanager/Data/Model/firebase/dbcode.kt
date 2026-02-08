package com.example.moneymanager.Data.Model.firebase

import android.app.DownloadManager
import com.google.firebase.firestore.FirebaseFirestore
import com.example.moneymanager.data.model.Transaction
import com.google.firebase.firestore.Query

class TransactionRepository {

    private val db = FirebaseFirestore.getInstance()
    private val collection = db.collection("transactions")

    fun addTransaction(transaction: Transaction) {
        val docRef = collection.document()
        val data = transaction.copy(id = docRef.id)
        docRef.set(data)
    }

    // ✅ FETCH TRANSACTIONS (REALTIME)
    fun getTransactions(onResult: (List<Transaction>) -> Unit) {
        collection
            .orderBy("date", DownloadManager.Query.Direction.DESCENDING)
            .addSnapshotListener { snapshot, _ ->
                val list = snapshot?.documents?.mapNotNull {
                    it.toObject(Transaction::class.java)
                } ?: emptyList()
                onResult(list)
            }
    }
}