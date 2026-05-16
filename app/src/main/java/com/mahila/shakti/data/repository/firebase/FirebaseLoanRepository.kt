package com.mahila.shakti.data.repository.firebase

import com.google.firebase.firestore.FirebaseFirestore
import com.mahila.shakti.data.local.entity.LoanEntity
import kotlinx.coroutines.tasks.await
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class FirebaseLoanRepository @Inject constructor() {
    private val firestore = FirebaseFirestore.getInstance()

    suspend fun uploadLoan(loan: LoanEntity) {
        firestore.collection("loans")
            .document(loan.id.toString())
            .set(loan)
            .await()
    }
}
