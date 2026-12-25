package com.dinartapp.navigation

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.dinartapp.datastore.UserSettings
import com.dinartapp.presentation.BudgetViewModel
import com.dinartapp.presentation.BudgetsScreen
import com.dinartapp.presentation.HomeScreen
import com.dinartapp.presentation.HomeViewModel
import com.dinartapp.presentation.SettingsScreen
import com.dinartapp.presentation.SettingsViewModel
import com.dinartapp.presentation.StatisticsScreen
import com.dinartapp.presentation.StatisticsViewModel
import com.dinartapp.presentation.TransactionViewModel
import com.dinartapp.presentation.TransactionsScreen
import com.dinartapp.theme.DinarTrackTheme
import com.dinartapp.util.Constants

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            val homeViewModel: HomeViewModel = viewModel()
            val transactionsViewModel: TransactionViewModel = viewModel()
            val statisticsViewModel: StatisticsViewModel = viewModel()
            val budgetViewModel: BudgetViewModel = viewModel()
            val settingsViewModel: SettingsViewModel = viewModel()

            val settingsState by settingsViewModel.uiState.collectAsState()
            val darkTheme = when (settingsState.theme) {
                UserSettings.THEME_LIGHT -> false
                UserSettings.THEME_DARK -> true
                else -> isSystemInDarkTheme()
            }

            DinarTrackTheme(darkTheme = darkTheme) {
                AppScaffold(
                    homeViewModel = homeViewModel,
                    transactionsViewModel = transactionsViewModel,
                    statisticsViewModel = statisticsViewModel,
                    budgetViewModel = budgetViewModel,
                    settingsViewModel = settingsViewModel
                )
            }
        }
    }
}

private object Routes {
    const val HOME = "home"
    const val TRANSACTIONS = "transactions"
    const val STATISTICS = "statistics"
    const val BUDGETS = "budgets"
    const val SETTINGS = "settings"
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppScaffold(
    homeViewModel: HomeViewModel,
    transactionsViewModel: TransactionViewModel,
    statisticsViewModel: StatisticsViewModel,
    budgetViewModel: BudgetViewModel,
    settingsViewModel: SettingsViewModel
) {
    var currentRoute by rememberSaveable { mutableStateOf(Routes.HOME) }
    var showAddTransaction by rememberSaveable { mutableStateOf(false) }

    val title = when (currentRoute) {
        Routes.TRANSACTIONS -> "Transactions"
        Routes.STATISTICS -> "Statistics"
        Routes.BUDGETS -> "Budgets"
        Routes.SETTINGS -> "Settings"
        else -> "DinarTrack"
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(title) },
                actions = {
                    when (currentRoute) {
                        Routes.HOME -> IconButton(onClick = homeViewModel::refreshData) {
                            Icon(Icons.Default.Refresh, contentDescription = "Refresh")
                        }
                        Routes.STATISTICS -> IconButton(onClick = statisticsViewModel::refreshData) {
                            Icon(Icons.Default.Refresh, contentDescription = "Refresh")
                        }
                    }
                }
            )
        },
        bottomBar = {
            BottomNavigation(
                currentRoute = currentRoute,
                onNavigate = { currentRoute = it }
            )
        },
        floatingActionButton = {
            if (currentRoute == Routes.HOME || currentRoute == Routes.TRANSACTIONS) {
                FloatingActionButton(onClick = { showAddTransaction = true }) {
                    Icon(Icons.Default.Add, contentDescription = "Add transaction")
                }
            }
        }
    ) { padding ->
        Box(Modifier.fillMaxSize().padding(padding)) {
            when (currentRoute) {
                Routes.TRANSACTIONS -> TransactionsScreen(
                    viewModel = transactionsViewModel,
                    onNavigate = { currentRoute = it }
                )
                Routes.STATISTICS -> StatisticsScreen(
                    viewModel = statisticsViewModel,
                    onNavigate = { currentRoute = it }
                )
                Routes.BUDGETS -> BudgetsScreen(
                    viewModel = budgetViewModel,
                    onNavigate = { currentRoute = it }
                )
                Routes.SETTINGS -> SettingsScreen(
                    viewModel = settingsViewModel,
                    onNavigate = { currentRoute = it }
                )
                else -> HomeScreen(
                    viewModel = homeViewModel,
                    onNavigate = { currentRoute = it }
                )
            }
        }
    }

    if (showAddTransaction) {
        AddTransactionDialog(
            onDismiss = { showAddTransaction = false },
            onSave = { amount, description, category, isIncome ->
                transactionsViewModel.addTransaction(amount, description, category, isIncome)
                homeViewModel.refreshData()
                statisticsViewModel.refreshData()
                showAddTransaction = false
            }
        )
    }
}

@Composable
private fun AddTransactionDialog(
    onDismiss: () -> Unit,
    onSave: (amount: Long, description: String, category: String, isIncome: Boolean) -> Unit
) {
    var isIncome by rememberSaveable { mutableStateOf(false) }
    var amountText by rememberSaveable { mutableStateOf("") }
    var description by rememberSaveable { mutableStateOf("") }
    var category by rememberSaveable { mutableStateOf(Constants.Categories.EXPENSE_CATEGORIES.first()) }

    LaunchedEffect(isIncome) {
        category = if (isIncome) {
            Constants.Categories.INCOME_CATEGORIES.first()
        } else {
            Constants.Categories.EXPENSE_CATEGORIES.first()
        }
    }

    val categories = if (isIncome) {
        Constants.Categories.INCOME_CATEGORIES
    } else {
        Constants.Categories.EXPENSE_CATEGORIES
    }

    val amountValue = amountText.toDoubleOrNull()
    val canSave = amountValue != null && amountValue > 0.0

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(if (isIncome) "New income" else "New expense") },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    FilterChip(
                        selected = !isIncome,
                        onClick = { isIncome = false },
                        label = { Text("Expense") }
                    )
                    FilterChip(
                        selected = isIncome,
                        onClick = { isIncome = true },
                        label = { Text("Income") }
                    )
                }

                OutlinedTextField(
                    value = amountText,
                    onValueChange = { amountText = it },
                    label = { Text("Amount (DZD)") },
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                    modifier = Modifier.fillMaxWidth()
                )

                OutlinedTextField(
                    value = description,
                    onValueChange = { description = it },
                    label = { Text("Description (optional)") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )

                Text("Category", style = MaterialTheme.typography.labelMedium)

                Row(
                    modifier = Modifier.horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    categories.forEach { option ->
                        FilterChip(
                            selected = category == option,
                            onClick = { category = option },
                            label = { Text(option) }
                        )
                    }
                }
            }
        },
        confirmButton = {
            Button(
                enabled = canSave,
                onClick = {
                    val minorUnits = ((amountValue ?: 0.0) * 100).toLong()
                    onSave(minorUnits, description, category, isIncome)
                }
            ) { Text("Save") }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text("Cancel") }
        }
    )
}
