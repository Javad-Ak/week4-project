package com.mse.expensesplit

import com.mse.expensesplit.data.ExpenseValidator
import com.mse.expensesplit.data.Member
import org.junit.Assert.assertNotNull
import org.junit.Test

class ExpenseValidatorTest {
    private val sara = Member(id = "sara", name = "Sara")
    private val members = listOf(sara)

    @Test
    fun validate_zeroAmount_returnsAmountError() {
        val errors = ExpenseValidator.validate(
            title = "Taxi", amountText = "0",
            payerId = sara.id, participantIds = listOf(sara.id),
            members = members
        )
        assertNotNull(errors.amount)
    }

    @Test
    fun validate_noParticipants_returnsError() {
        val errors = ExpenseValidator.validate(
            title = "Taxi", amountText = "100",
            payerId = sara.id, participantIds = emptyList(),
            members = members
        )
        assertNotNull(errors.participants)
    }

    @Test
    fun validate_blankTitle_returnsTitleError() {
        val errors = ExpenseValidator.validate(
            title = "   ", amountText = "100",
            payerId = sara.id, participantIds = listOf(sara.id),
            members = members
        )
        assertNotNull(errors.title)
    }

    @Test
    fun validate_negativeAmount_returnsAmountError() {
        val errors = ExpenseValidator.validate(
            title = "Taxi", amountText = "-50",
            payerId = sara.id, participantIds = listOf(sara.id),
            members = members
        )
        assertNotNull(errors.amount)
    }

    @Test
    fun validate_nonNumericAmount_returnsAmountError() {
        val errors = ExpenseValidator.validate(
            title = "Taxi", amountText = "abc",
            payerId = sara.id, participantIds = listOf(sara.id),
            members = members
        )
        assertNotNull(errors.amount)
    }

    @Test
    fun validate_nullPayer_returnsPayerError() {
        val errors = ExpenseValidator.validate(
            title = "Taxi", amountText = "100",
            payerId = null, participantIds = listOf(sara.id),
            members = members
        )
        assertNotNull(errors.payer)
    }

    @Test
    fun validate_unknownPayer_returnsPayerError() {
        val errors = ExpenseValidator.validate(
            title = "Taxi", amountText = "100",
            payerId = "unknown", participantIds = listOf(sara.id),
            members = members
        )
        assertNotNull(errors.payer)
    }
}
