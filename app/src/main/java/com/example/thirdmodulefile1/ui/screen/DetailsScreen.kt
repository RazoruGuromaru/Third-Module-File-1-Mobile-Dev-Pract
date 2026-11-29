package com.example.thirdmodulefile1.ui.screen

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.thirdmodulefile1.ui.CardItem
import com.example.thirdmodulefile1.ui.cardByTitle
import com.example.thirdmodulefile1.ui.cardList
import com.example.thirdmodulefile1.ui.theme.ThirdModuleFile1Theme

@Composable
fun DetailsScreen(
    itemTitle: String,
    modifier: Modifier = Modifier,
) {
    CardDetailsPane(
        item = cardByTitle(itemTitle),
        modifier = modifier,
    )
}

@Composable
fun CardDetailsPane(
    item: CardItem?,
    modifier: Modifier = Modifier,
) {
    if (item == null) {
        Box(
            modifier = modifier
                .fillMaxSize()
                .padding(24.dp),
            contentAlignment = Alignment.Center,
        ) {
            Text(
                text = "Выберите карточку слева",
                style = MaterialTheme.typography.titleMedium,
            )
        }
        return
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Image(
            painter = painterResource(id = item.imageResource),
            contentDescription = item.title,
            modifier = Modifier
                .size(160.dp)
                .clip(MaterialTheme.shapes.large),
            contentScale = ContentScale.Crop,
        )
        Text(
            text = item.title,
            modifier = Modifier.padding(top = 16.dp),
            style = MaterialTheme.typography.headlineMedium,
        )
        Text(
            text = item.content,
            modifier = Modifier.padding(top = 8.dp),
            style = MaterialTheme.typography.bodyLarge,
        )
        HorizontalDivider(modifier = Modifier.padding(vertical = 16.dp))
        Text(
            text = "Экран Details. Здесь отображается информация о выбранной карточке. " +
                "В компактном макете переход выполняется через " +
                "navController.navigate(Details(itemTitle)), " +
                "а в широком макете детали показываются в правой колонке.",
            style = MaterialTheme.typography.bodyMedium,
        )
    }
}

@Preview(name = "Details", showBackground = true)
@Composable
private fun DetailsScreenPreview() {
    ThirdModuleFile1Theme {
        DetailsScreen(itemTitle = cardList.first().title)
    }
}

@Preview(name = "Details — ничего не выбрано", showBackground = true)
@Composable
private fun DetailsScreenEmptyPreview() {
    ThirdModuleFile1Theme {
        CardDetailsPane(item = null)
    }
}
