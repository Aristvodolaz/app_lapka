package com.lapka.feature.animal.presentation

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.lapka.core.ui.R

@Composable
fun AnimalDetailScreen(
    onBackClick: () -> Unit,
    onShareClick: () -> Unit = {},
    onFavoriteClick: () -> Unit = {},
    onTakeHomeClick: () -> Unit = {},
    onHelpClick: () -> Unit = {},
    onVolunteerClick: () -> Unit = {}
) {
    val scrollState = rememberScrollState()
    val heroBg = colorResource(R.color.animal_detail_hero_bg)
    val heroHeight = dimensionResource(R.dimen.animal_detail_hero_height)
    val cardOverlap = dimensionResource(R.dimen.animal_detail_card_overlap)
    val cardTopRadius = dimensionResource(R.dimen.animal_detail_card_top_radius)
    val cardShadow = dimensionResource(R.dimen.animal_detail_card_shadow)
    val contentHorizontal = dimensionResource(R.dimen.animal_detail_content_horizontal)
    val tagNeedHelpBg = colorResource(R.color.animal_detail_tag_need_help_bg)
    val tagUrgentBg = colorResource(R.color.animal_detail_tag_urgent_bg)
    val btnTakeHome = colorResource(R.color.animal_detail_btn_take_home)
    val btnHelpBg = colorResource(R.color.animal_detail_btn_help_bg)
    val btnHelpText = colorResource(R.color.animal_detail_btn_help_text)
    val btnVolunteerBg = colorResource(R.color.animal_detail_btn_volunteer_bg)
    val btnVolunteerText = colorResource(R.color.animal_detail_btn_volunteer_text)
    val textPrimaryDark = colorResource(R.color.text_primary_dark)
    val btnPrimaryHeight = dimensionResource(R.dimen.animal_detail_btn_primary_height)
    val btnRadiusPrimary = dimensionResource(R.dimen.animal_detail_btn_radius_primary)
    val btnRadiusSecondary = dimensionResource(R.dimen.animal_detail_btn_radius_secondary)
    val btnSecondaryHeight = dimensionResource(R.dimen.animal_detail_btn_secondary_height)

    Box(modifier = Modifier.fillMaxSize().background(heroBg)) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(scrollState)
        ) {
            // Hero-изображение: на всю ширину, скроллится вместе с контентом
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(heroHeight)
                    .background(
                        Brush.verticalGradient(
                            listOf(heroBg, heroBg.copy(alpha = 0.98f))
                        )
                    ),
                contentAlignment = Alignment.Center
            ) {
                Text("🐕", fontSize = 160.sp)
            }

            // Белая карточка с закруглёнными верхними углами, наезжает на hero
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .offset(y = 0.dp - cardOverlap)
                    .shadow(cardShadow, RoundedCornerShape(topStart = cardTopRadius, topEnd = cardTopRadius))
                    .clip(RoundedCornerShape(topStart = cardTopRadius, topEnd = cardTopRadius))
                    .background(colorResource(R.color.white))
                    .padding(horizontal = contentHorizontal)
                    .padding(top = cardOverlap + dimensionResource(R.dimen.padding_large))
            ) {
                // Теги в начале карточки
                val tagDotSize = dimensionResource(R.dimen.animal_detail_tag_dot_size)
                val tagRadiusPill = dimensionResource(R.dimen.animal_detail_tag_radius_pill)
                val tagRadiusRect = dimensionResource(R.dimen.animal_detail_tag_radius_rect)
                Row(
                    horizontalArrangement = Arrangement.spacedBy(dimensionResource(R.dimen.padding_small)),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(
                        modifier = Modifier
                            .clip(RoundedCornerShape(tagRadiusPill))
                            .background(tagNeedHelpBg)
                            .padding(horizontal = dimensionResource(R.dimen.radius_medium), vertical = 6.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .size(tagDotSize)
                                .clip(CircleShape)
                                .background(tagUrgentBg)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            "Нужна помощь",
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Medium,
                            color = colorResource(R.color.black)
                        )
                    }
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(tagRadiusRect))
                            .background(tagUrgentBg)
                            .padding(horizontal = dimensionResource(R.dimen.radius_medium), vertical = 6.dp)
                    ) {
                        Text(
                            "СРОЧНО",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            color = colorResource(R.color.white)
                        )
                    }
                }

                // Имя
                Text(
                    "Дружок",
                    modifier = Modifier.padding(top = dimensionResource(R.dimen.padding_medium).minus(2.dp)),
                    fontSize = dimensionResource(R.dimen.text_size_headline).value.sp,
                    fontWeight = FontWeight.Bold,
                    color = textPrimaryDark
                )

                // Локация и возраст в одном блоке (как в целевом дизайне)
                Row(
                    modifier = Modifier.padding(top = 4.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("📍", fontSize = dimensionResource(R.dimen.text_size_body).value.sp)
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        "Измайлово",
                        fontSize = dimensionResource(R.dimen.text_size_body).value.sp,
                        color = Color.Gray
                    )
                    Spacer(modifier = Modifier.width(dimensionResource(R.dimen.radius_medium)))
                    Text(
                        "•",
                        fontSize = dimensionResource(R.dimen.text_size_body).value.sp,
                        color = Color.LightGray
                    )
                    Spacer(modifier = Modifier.width(dimensionResource(R.dimen.radius_medium)))
                    Text(
                        "4 года",
                        fontSize = dimensionResource(R.dimen.text_size_body).value.sp,
                        color = Color.Gray
                    )
                }

                // Карточки: Возраст, Вид, Приют — одинаковая высота, увеличенные отступы
                val infoCardsHeight = dimensionResource(R.dimen.animal_detail_info_cards_row_height)
                val infoCardsSpacing = dimensionResource(R.dimen.animal_detail_info_cards_spacing)
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(infoCardsHeight),
                    horizontalArrangement = Arrangement.spacedBy(infoCardsSpacing)
                ) {
                    DetailInfoCard(
                        label = "Возраст",
                        value = "4 года",
                        icon = "🎂",
                        modifier = Modifier.weight(1f).fillMaxHeight()
                    )
                    DetailInfoCard(
                        label = "Вид",
                        value = "Собака",
                        icon = "🐕",
                        modifier = Modifier.weight(1f).fillMaxHeight()
                    )
                    DetailInfoCard(
                        label = "Приют",
                        value = "Пушистый дом",
                        icon = "🏠",
                        modifier = Modifier.weight(1f).fillMaxHeight()
                    )
                }

                // История
                Row(
                    modifier = Modifier.padding(top = dimensionResource(R.dimen.padding_huge).minus(12.dp)),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("📖", fontSize = 20.sp)
                    Spacer(modifier = Modifier.width(dimensionResource(R.dimen.padding_small)))
                    Text(
                        "История",
                        fontSize = dimensionResource(R.dimen.text_size_button).value.sp,
                        fontWeight = FontWeight.Bold,
                        color = textPrimaryDark
                    )
                }
                Text(
                    text = "Живёт у подъезда уже месяц. Дружелюбный, хорошо идёт на контакт.",
                    modifier = Modifier.padding(top = dimensionResource(R.dimen.padding_small)),
                    fontSize = 15.sp,
                    color = Color.Gray,
                    lineHeight = 22.sp
                )

                // Здоровье
                val healthChipBg = colorResource(R.color.animal_detail_health_chip_bg)
                val healthChipBorder = colorResource(R.color.animal_detail_health_chip_border)
                val healthChipText = colorResource(R.color.animal_detail_health_chip_text)
                val sectionDivider = colorResource(R.color.animal_detail_section_divider)
                Row(
                    modifier = Modifier.padding(top = dimensionResource(R.dimen.padding_large)),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("🩺", fontSize = 20.sp)
                    Spacer(modifier = Modifier.width(dimensionResource(R.dimen.padding_small)))
                    Text(
                        "Здоровье",
                        fontSize = dimensionResource(R.dimen.text_size_button).value.sp,
                        fontWeight = FontWeight.Bold,
                        color = textPrimaryDark
                    )
                }
                Row(
                    modifier = Modifier.padding(top = dimensionResource(R.dimen.padding_small)),
                    horizontalArrangement = Arrangement.spacedBy(dimensionResource(R.dimen.padding_small)),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    HealthChip(text = "Вакцинирован", bg = healthChipBg, border = healthChipBorder, textColor = healthChipText)
                    HealthChip(text = "Стерилизован", bg = healthChipBg, border = healthChipBorder, textColor = healthChipText)
                }

                // Разделитель
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = dimensionResource(R.dimen.padding_large))
                        .height(1.dp)
                        .background(sectionDivider)
                )

                // Приют
                Row(
                    modifier = Modifier.padding(top = dimensionResource(R.dimen.padding_large)),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("🏠", fontSize = 20.sp)
                    Spacer(modifier = Modifier.width(dimensionResource(R.dimen.padding_small)))
                    Text(
                        "Приют",
                        fontSize = dimensionResource(R.dimen.text_size_button).value.sp,
                        fontWeight = FontWeight.Bold,
                        color = textPrimaryDark
                    )
                }
                Text(
                    text = "Пушистый дом",
                    modifier = Modifier.padding(top = dimensionResource(R.dimen.padding_small)),
                    fontSize = dimensionResource(R.dimen.text_size_body).value.sp,
                    color = Color.Gray
                )
                Text(
                    text = "Волонтёр: Анна М.",
                    modifier = Modifier.padding(top = 2.dp),
                    fontSize = dimensionResource(R.dimen.text_size_small).value.sp,
                    color = Color.Gray
                )

                // Отступ снизу, чтобы контент не обрезался под фиксированной панелью кнопок
                Spacer(modifier = Modifier.height(220.dp))
            }
        }

        // Фиксированная панель кнопок внизу экрана (белый фон, тень — не обрезается)
        Column(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth()
                .shadow(8.dp, RoundedCornerShape(topStart = 16.dp, topEnd = 16.dp))
                .background(colorResource(R.color.white))
                .padding(horizontal = contentHorizontal)
                .padding(top = dimensionResource(R.dimen.padding_medium))
                .padding(bottom = dimensionResource(R.dimen.padding_medium))
                .navigationBarsPadding()
        ) {
            Button(
                onClick = onTakeHomeClick,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(btnPrimaryHeight),
                shape = RoundedCornerShape(btnRadiusPrimary),
                colors = ButtonDefaults.buttonColors(containerColor = btnTakeHome),
                elevation = ButtonDefaults.buttonElevation(
                    defaultElevation = dimensionResource(R.dimen.animal_detail_card_elevation),
                    pressedElevation = 4.dp
                )
            ) {
                Text("🏠", fontSize = 20.sp)
                Spacer(modifier = Modifier.width(dimensionResource(R.dimen.padding_small)))
                Text(
                    "Взять домой",
                    fontSize = 17.sp,
                    fontWeight = FontWeight.Bold,
                    color = colorResource(R.color.white)
                )
            }
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = dimensionResource(R.dimen.radius_medium)),
                horizontalArrangement = Arrangement.spacedBy(dimensionResource(R.dimen.radius_medium))
            ) {
                Button(
                    onClick = onHelpClick,
                    modifier = Modifier
                        .weight(1f)
                        .height(btnSecondaryHeight),
                    shape = RoundedCornerShape(btnRadiusSecondary),
                    colors = ButtonDefaults.buttonColors(containerColor = btnHelpBg),
                    elevation = null
                ) {
                    Text("💚", fontSize = 18.sp)
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        "Помочь",
                        fontSize = 15.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = btnHelpText
                    )
                }
                Button(
                    onClick = onVolunteerClick,
                    modifier = Modifier
                        .weight(1f)
                        .height(btnSecondaryHeight),
                    shape = RoundedCornerShape(btnRadiusSecondary),
                    colors = ButtonDefaults.buttonColors(containerColor = btnVolunteerBg),
                    elevation = null
                ) {
                    Text("📞", fontSize = 18.sp)
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        "Волонтёр",
                        fontSize = 15.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = btnVolunteerText
                    )
                }
            }
        }

        // Кнопки поверх hero (назад, поделиться, избранное)
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .statusBarsPadding()
                .padding(horizontal = dimensionResource(R.dimen.padding_medium), vertical = dimensionResource(R.dimen.radius_medium)),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconCircleButton(icon = "←", onClick = onBackClick)
            Row(horizontalArrangement = Arrangement.spacedBy(dimensionResource(R.dimen.radius_medium))) {
                IconCircleButton(icon = "↑", onClick = onShareClick)
                IconCircleButton(icon = "♡", onClick = onFavoriteClick)
            }
        }
    }
}

@Composable
private fun IconCircleButton(
    icon: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val iconSize = dimensionResource(R.dimen.animal_detail_icon_button_size)
    val shadowSize = dimensionResource(R.dimen.animal_detail_icon_button_shadow)
    Box(
        modifier = modifier
            .size(iconSize)
            .shadow(shadowSize, CircleShape)
            .clip(CircleShape)
            .background(colorResource(R.color.white).copy(alpha = 0.95f))
            .clickable(onClick = onClick),
        contentAlignment = Alignment.Center
    ) {
        Text(icon, fontSize = 22.sp, color = colorResource(R.color.black))
    }
}
@Composable
private fun DetailInfoCard(
    label: String,
    value: String,
    icon: String,
    modifier: Modifier = Modifier
) {

    // Меньший радиус — контент не обрезается по скруглению
    val cardRadius = dimensionResource(R.dimen.radius_medium)
    val cardElevation = dimensionResource(R.dimen.animal_detail_card_elevation)
    val cardPadding = dimensionResource(R.dimen.animal_detail_card_inner_padding)
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(cardRadius),
        colors = CardDefaults.cardColors(containerColor = colorResource(R.color.white)),
        elevation = CardDefaults.cardElevation(defaultElevation = cardElevation)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(cardPadding),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(icon, fontSize = 18.sp)

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                label,
                fontSize = 12.sp,
                color = Color.Gray,
                textAlign = TextAlign.Center
            )

            Text(
                value,
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center,
                maxLines = 2
            )
        }
    }
}
@Composable
private fun HealthChip(
    text: String,
    bg: Color,
    border: Color,
    textColor: Color,
    modifier: Modifier = Modifier
) {
    val radius = dimensionResource(R.dimen.animal_detail_tag_radius_pill)
    Box(
        modifier = modifier
            .clip(RoundedCornerShape(radius))
            .background(bg)
            .border(1.dp, border, RoundedCornerShape(radius))
            .padding(horizontal = dimensionResource(R.dimen.radius_medium), vertical = 6.dp)
    ) {
        Text(
            text = text,
            fontSize = dimensionResource(R.dimen.text_size_body).value.sp,
            fontWeight = FontWeight.Medium,
            color = textColor
        )
    }
}
