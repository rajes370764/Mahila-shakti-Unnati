package com.mahila.shakti.domain.usecase

import javax.inject.Inject
import kotlin.math.pow

class CalculateLoanEmiUseCase @Inject constructor() {
    /**
     * EMI = [P x R x (1+R)^N] / [(1+R)^N - 1]
     * P = Principal amount
     * R = Monthly interest rate (Annual rate / 12 / 100)
     * N = Number of monthly installments
     */
    operator fun invoke(principal: Double, annualInterestRate: Double, durationMonths: Int): Double {
        if (durationMonths <= 0) return 0.0
        val r = annualInterestRate / 12 / 100
        if (r == 0.0) return principal / durationMonths
        
        val numerator = principal * r * (1 + r).pow(durationMonths.toDouble())
        val denominator = (1 + r).pow(durationMonths.toDouble()) - 1
        
        return numerator / denominator
    }
}
