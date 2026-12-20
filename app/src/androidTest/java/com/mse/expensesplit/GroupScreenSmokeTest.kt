package com.mse.expensesplit

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.mse.expensesplit.data.GroupStore
import com.mse.expensesplit.ui.screens.GroupScreen
import com.mse.expensesplit.ui.theme.ExpenseSplitTheme
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

/**
 * Checks that the instrumented-test setup works: the group screen opens on a
 * device and shows its form. Week 4 UI tests go next to this file.
 */
@RunWith(AndroidJUnit4::class)
class GroupScreenSmokeTest {

    @get:Rule
    val rule = createComposeRule()

    @Test
    fun groupScreen_showsExpenseForm() {
        val group = GroupStore.createGroup("Trip")
        rule.setContent { ExpenseSplitTheme { GroupScreen(group.id) } }

        rule.onNodeWithTag("expenseTitle").assertIsDisplayed()
        rule.onNodeWithTag("receiptEmpty").assertIsDisplayed()
    }
}
