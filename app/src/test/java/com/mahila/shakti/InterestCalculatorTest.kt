package com.mahila.shakti

import com.mahila.shakti.util.InterestCalculator
import org.junit.Assert.*
import org.junit.Test

class InterestCalculatorTest {

    @Test
    fun `simple interest calculated correctly for 12 months`() {
        val interest = InterestCalculator.calculateInterest(
            principal = 12000.0,
            annualRate = 12.0,
            termMonths = 12
        )
        assertEquals(1440.0, interest, 0.01)
    }

    @Test
    fun `simple interest for 6 months is half of annual`() {
        val i6  = InterestCalculator.calculateInterest(10000.0, 12.0, 6)
        val i12 = InterestCalculator.calculateInterest(10000.0, 12.0, 12)
        assertEquals(i12 / 2, i6, 0.01)
    }

    @Test
    fun `total repayable equals principal plus interest`() {
        val total = InterestCalculator.totalRepayable(5000.0, 10.0, 12)
        assertEquals(5500.0, total, 0.01)
    }

    @Test
    fun `zero interest rate returns zero interest`() {
        val interest = InterestCalculator.calculateInterest(10000.0, 0.0, 12)
        assertEquals(0.0, interest, 0.0)
    }

    @Test
    fun `monthly instalment is total divided by term`() {
        val monthly = InterestCalculator.monthlyInstalment(6000.0, 12.0, 12)
        val expected = (6000.0 + 720.0) / 12
        assertEquals(expected, monthly, 0.01)
    }
}
