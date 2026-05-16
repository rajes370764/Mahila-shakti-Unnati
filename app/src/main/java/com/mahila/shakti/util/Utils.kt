package com.mahila.shakti.util

import java.text.SimpleDateFormat
import java.time.LocalDate
import java.time.ZoneId
import java.time.temporal.ChronoUnit
import java.util.Date
import java.util.Locale

object InterestCalculator {

    /** Simple interest: I = (P × R × T) / 100  where T = months / 12 */
    fun calculateInterest(principal: Double, annualRate: Double, termMonths: Int): Double {
        val time = termMonths / 12.0
        return (principal * annualRate * time) / 100.0
    }

    fun totalRepayable(principal: Double, annualRate: Double, termMonths: Int): Double =
        principal + calculateInterest(principal, annualRate, termMonths)

    fun monthlyInstalment(principal: Double, annualRate: Double, termMonths: Int): Double =
        totalRepayable(principal, annualRate, termMonths) / termMonths
}

object Formatter {

    private val dateFormat = SimpleDateFormat("dd MMM yyyy", Locale.getDefault())
    private val shortDateFormat = SimpleDateFormat("dd MMM", Locale.getDefault())

    fun formatDate(timestamp: Long): String =
        dateFormat.format(Date(timestamp))

    fun formatShortDate(timestamp: Long): String =
        shortDateFormat.format(Date(timestamp))

    fun formatCurrency(amount: Double): String =
        "₹ %,.2f".format(amount)

    fun formatCurrencyShort(amount: Double): String = when {
        amount >= 100_000 -> "₹%.1fL".format(amount / 100_000)
        amount >= 1_000   -> "₹%.1fK".format(amount / 1_000)
        else              -> "₹%.0f".format(amount)
    }
}

object Validator {
    fun isValidName(name: String): Boolean = name.trim().length >= 2
    fun isValidPhone(phone: String): Boolean = phone.matches(Regex("^[6-9]\\d{9}$"))
    fun isValidAmount(amount: String): Boolean = amount.toDoubleOrNull()?.let { it > 0 } ?: false
    fun isValidRate(rate: String): Boolean = rate.toDoubleOrNull()?.let { it in 0.01..100.0 } ?: false
    fun isValidTerm(term: String): Boolean = term.toIntOrNull()?.let { it in 1..60 } ?: false

    fun validateAmount(value: String): Boolean {
        return value.toDoubleOrNull()?.let { it > 0 } ?: false
    }

    fun calculatePendingWeeks(lastSavingsDate: Long, currentDate: Long = System.currentTimeMillis()): Int {
        val last = java.time.Instant.ofEpochMilli(lastSavingsDate).atZone(ZoneId.systemDefault()).toLocalDate()
        val current = java.time.Instant.ofEpochMilli(currentDate).atZone(ZoneId.systemDefault()).toLocalDate()
        return ChronoUnit.WEEKS.between(last, current).toInt().coerceAtLeast(0)
    }
}
