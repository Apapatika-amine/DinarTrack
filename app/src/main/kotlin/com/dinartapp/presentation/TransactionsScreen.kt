package com.dinartapp.presentation

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ReceiptLong
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.dinartapp.data.TransactionEntity

@Composable
fun TransactionsScreen(
    viewModel: TransactionViewModel,
    onNavigate: (String) -> Unit
) {
    val uiState by viewModel.uiState.collectAsState()
    var pendingDelete by remember { mutableStateOf<TransactionEntity?>(null) }

    when {
        uiState.loading -> LoadingState()
        uiState.error != null -> ErrorState(uiState.error!!, viewModel::refreshData)
        else -> {
            val filtered = when (uiState.filter) {
                TransactionFilter.ALL -> uiState.transactions
                TransactionFilter.INCOME -> uiState.transactions.filter { it.type == 0 }
                TransactionFilter.EXPENSE -> uiState.transactions.filter { it.type == 1 }
            }

            Column(Modifier.fillMaxSize()) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 8.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    FilterChip(
                        selected = uiState.filter == TransactionFilter.ALL,
                        onClick = { viewModel.setFilter(TransactionFilter.ALL) },
                        label = { Text("All") }
                    )
                    FilterChip(
                        selected = uiState.filter == TransactionFilter.INCOME,
                        onClick = { viewModel.setFilter(TransactionFilter.INCOME) },
                        label = { Text("Income") }
                    )
                    FilterChip(
                        selected = uiState.filter == TransactionFilter.EXPENSE,
                        onClick = { viewModel.setFilter(TransactionFilter.EXPENSE) },
                        label = { Text("Expenses") }
                    )
                }

                if (filtered.isEmpty()) {
                    EmptyState(
                        icon = Icons.Default.ReceiptLong,
                        text = when (uiState.filter) {
                            TransactionFilter.INCOME -> "No income transactions"
                            TransactionFilter.EXPENSE -> "No expense transactions"
                            TransactionFilter.ALL -> "No transactions yet"
                        },
                        modifier = Modifier.weight(1f)
                    )
                } else {
                    LazyColumn(
                        modifier = Modifier.weight(1f),
                        contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 4.dp, bottom = 88.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        items(filtered, key = { it.id }) { transaction ->
                            TransactionRow(
                                transaction = transaction,
                                onDelete = { pendingDelete = transaction }
                            )
                        }
                    }
                }
            }
        }
    }

    pendingDelete?.let { transaction ->
        AlertDialog(
            onDismissRequest = { pendingDelete = null },
            title = { Text("Delete transaction?") },
            text = {
                Text(
                    "${transaction.description.ifBlank { transaction.category }} — " +
                        formatMoney(transaction.amount)
                )
            },
            confirmButton = {
                Button(
                    onClick = {
                        viewModel.deleteTransaction(transaction.id)
                        pendingDelete = null
                    }
                ) { Text("Delete") }
            },
            dismissButton = {
                TextButton(onClick = { pendingDelete = null }) { Text("Cancel") }
            }
        )
    }
}
