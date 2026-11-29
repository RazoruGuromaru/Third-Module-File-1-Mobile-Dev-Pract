package com.example.thirdmodulefile1.ui

import androidx.annotation.DrawableRes
import com.example.thirdmodulefile1.R

data class CardItem(
    @DrawableRes val imageResource: Int,
    val title: String,
    val content: String,
)

val cardList: List<CardItem> = listOf(
    CardItem(
        imageResource = R.drawable.card_symbol_cherry,
        title = "Вишня",
        content = "Две красные ягоды на веточке.",
    ),
    CardItem(
        imageResource = R.drawable.card_symbol_lemon,
        title = "Лимон",
        content = "Жёлтый плод целиком и половинка рядом.",
    ),
    CardItem(
        imageResource = R.drawable.card_symbol_bell,
        title = "Колокольчик",
        content = "Колокол. Звенит.",
    ),
    CardItem(
        imageResource = R.drawable.card_symbol_star,
        title = "Звезда",
        content = "Пятиконечная звезда жёлтого цвета.",
    ),
    CardItem(
        imageResource = R.drawable.card_symbol_pineapple,
        title = "Ананас",
        content = "Ананас.",
    ),
    CardItem(
        imageResource = R.drawable.card_symbol_diamond,
        title = "Бриллиант",
        content = "Камень с огранкой: светлый центр и голубые грани.",
    ),
    CardItem(
        imageResource = R.drawable.card_symbol_seven,
        title = "Семёрка",
        content = "Цифра 7 с тенью.",
    ),
)

fun cardByTitle(title: String?): CardItem? = cardList.firstOrNull { it.title == title }
