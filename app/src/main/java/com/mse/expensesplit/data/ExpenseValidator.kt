package com.mse.expensesplit.data

data class ExpenseErrors(
    val title: String? = null,
    val amount: String? = null,
    val payer: String? = null,
    val participants: String? = null
)

object ExpenseValidator {
    fun validate(
        title: String,
        amountText: String,
        payerId: String?,
        participantIds: List<String>,
        members: List<Member>
    ): ExpenseErrors {
        val parsedAmount = amountText.trim().toLongOrNull()
        return ExpenseErrors(
            title = if (title.isBlank()) "Title is required" else null,
            amount = if (parsedAmount == null || parsedAmount <= 0L) "Amount must be a positive whole number" else null,
            payer = if (payerId == null || members.none { it.id == payerId }) "Select a valid payer" else null,
            participants = if (participantIds.isEmpty()) "Select at least one participant" else null
        )
    }
}
