package com.example.thirdmodulefile1.ui.screen

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.VerticalDivider
import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.thirdmodulefile1.ui.CardItem
import com.example.thirdmodulefile1.ui.CardList
import com.example.thirdmodulefile1.ui.cardByTitle
import com.example.thirdmodulefile1.ui.cardList
import com.example.thirdmodulefile1.ui.theme.ThirdModuleFile1Theme

@Composable
fun AdaptiveHomeScreen(
    windowWidthSizeClass: WindowWidthSizeClass,
    onItemClick: (CardItem) -> Unit,
    modifier: Modifier = Modifier,
) {
    var selectedTitle by rememberSaveable { mutableStateOf<String?>(null) }

    when (windowWidthSizeClass) {
        WindowWidthSizeClass.Medium,
        WindowWidthSizeClass.Expanded,
        -> {
            Row(modifier = modifier.fillMaxSize()) {
                CardList(
                    items = cardList,
                    onItemClick = { item -> selectedTitle = item.title },
                    selectedTitle = selectedTitle,
                    modifier = Modifier.weight(0.4f),
                )
                VerticalDivider()
                CardDetailsPane(
                    item = cardByTitle(selectedTitle),
                    modifier = Modifier.weight(0.6f),
                )
            }
        }

        else -> {
            Column(modifier = modifier.fillMaxSize()) {
                Button(
                    onClick = { onItemClick(cardList.first()) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 12.dp, vertical = 8.dp),
                ) {
                    Text(text = "Перейти на экран Details")
                }
                CardList(
                    items = cardList,
                    onItemClick = onItemClick,
                    modifier = Modifier.weight(1f),
                )
            }
        }
    }
}

@Preview(name = "Compact — одна колонка", showBackground = true, widthDp = 411, heightDp = 860)
@Composable
private fun AdaptiveHomeCompactPreview() {
    ThirdModuleFile1Theme {
        AdaptiveHomeScreen(
            windowWidthSizeClass = WindowWidthSizeClass.Compact,
            onItemClick = {},
        )
    }
}

@Preview(name = "Expanded — две колонки", showBackground = true, widthDp = 1000, heightDp = 700)
@Composable
private fun AdaptiveHomeExpandedPreview() {
    ThirdModuleFile1Theme {
        AdaptiveHomeScreen(
            windowWidthSizeClass = WindowWidthSizeClass.Expanded,
            onItemClick = {},
        )
    }
}
