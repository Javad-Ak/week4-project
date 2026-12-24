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
    ): ExpenseErrors = ExpenseErrors(
        title = if (title.isBlank()) "Title is required" else null,
        amount = if (amountText.trim().toLongOrNull() == 0L) "Amount must be greater than zero" else null,
        participants = if (participantIds.isEmpty()) "Select at least one participant" else null
    )
}
