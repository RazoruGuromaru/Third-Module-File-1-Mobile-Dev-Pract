package com.example.thirdmodulefile1.ui.screen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.thirdmodulefile1.ui.theme.ThirdModuleFile1Theme
import com.example.thirdmodulefile1.ui.viewmodel.CounterViewModel

@Composable
fun CounterScreen(
    modifier: Modifier = Modifier,
    counterViewModel: CounterViewModel = viewModel(),
) {
    CounterScreenContent(
        count = counterViewModel.count,
        onIncrement = { counterViewModel.increment() },
        onReset = { counterViewModel.reset() },
        modifier = modifier,
    )
}

@Composable
private fun CounterScreenContent(
    count: Int,
    onIncrement: () -> Unit,
    onReset: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
    ) {
        Text(
            text = "Значение счётчика",
            style = MaterialTheme.typography.titleMedium,
        )
        Text(
            text = count.toString(),
            modifier = Modifier.padding(vertical = 16.dp),
            style = MaterialTheme.typography.displayLarge,
        )
        Button(
            onClick = onIncrement,
            modifier = Modifier.padding(bottom = 8.dp),
        ) {
            Text(text = "Увеличить")
        }
        TextButton(onClick = onReset) {
            Text(text = "Сбросить")
        }
        Text(
            text = "Значение хранится в CounterViewModel, поэтому не сбрасывается " +
                "при повороте экрана и других изменениях конфигурации.",
            modifier = Modifier.padding(top = 24.dp),
            style = MaterialTheme.typography.bodyMedium,
            textAlign = TextAlign.Center,
        )
    }
}

@Preview(name = "Счётчик", showBackground = true)
@Composable
private fun CounterScreenPreview() {
    ThirdModuleFile1Theme {
        CounterScreenContent(
            count = 5,
            onIncrement = {},
            onReset = {},
        )
    }
}
