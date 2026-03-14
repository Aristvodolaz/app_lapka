package com.lapka.feature.animal.presentation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun AnimalDetailScreen(
    onBackClick: () -> Unit
) {
    Box(modifier = Modifier.fillMaxSize().background(Color(0xFFFFF7F5))) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
        ) {
            // Header Image Box
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(350.dp)
                    .background(Color.White)
            ) {
                // Back Button
                IconButton(
                    onClick = onBackClick,
                    modifier = Modifier.padding(24.dp).size(48.dp).clip(RoundedCornerShape(12.dp)).background(Color.White.copy(alpha = 0.8f))
                ) {
                    Text("←", fontSize = 24.sp)
                }
                
                // Favorite Button
                IconButton(
                    onClick = {},
                    modifier = Modifier.align(Alignment.TopEnd).padding(24.dp).size(48.dp).clip(RoundedCornerShape(12.dp)).background(Color.White.copy(alpha = 0.8f))
                ) {
                    Text("❤️", fontSize = 24.sp)
                }

                // Illustration
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Text("🐱", fontSize = 150.sp)
                }
                
                // Badge
                Box(
                    modifier = Modifier
                        .align(Alignment.BottomStart)
                        .padding(24.dp)
                        .clip(RoundedCornerShape(8.dp))
                        .background(Color(0xFFE0F2F1))
                        .padding(horizontal = 16.dp, vertical = 8.dp)
                ) {
                    Text("Ищет дом", color = Color(0xFF00897B), fontWeight = FontWeight.Bold)
                }
            }

            // Info Section
            Column(modifier = Modifier.padding(24.dp)) {
                Row(horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
                    Text("Барсик", fontSize = 32.sp, fontWeight = FontWeight.Bold)
                    Box(modifier = Modifier.clip(RoundedCornerShape(12.dp)).background(Color(0xFFFDE9E4)).padding(horizontal = 16.dp, vertical = 8.dp)) {
                        Text("2 года", color = Color(0xFFFF8A65))
                    }
                }
                Text("📍 Москва, Сокольники", color = Color.Gray)
                
                Spacer(modifier = Modifier.height(24.dp))
                
                // Stats Row
                Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    InfoCard(title = "Возраст", value = "2 года", icon = "🎂", modifier = Modifier.weight(1f))
                    InfoCard(title = "Тип", value = "Кошка", icon = "🐱", modifier = Modifier.weight(1f))
                    InfoCard(title = "Статус", value = "Здоров", icon = "💚", modifier = Modifier.weight(1f))
                }

                Spacer(modifier = Modifier.height(32.dp))
                Text("История 📖", fontSize = 20.sp, fontWeight = FontWeight.Bold)
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "Найден на улице после дождя. Ласковый и игривый, любит людей.",
                    color = Color.Gray,
                    lineHeight = 24.sp
                )

                Spacer(modifier = Modifier.height(24.dp))
                
                // Health Badge
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(20.dp))
                        .background(Color(0xFFE0F2F1))
                        .padding(20.dp)
                ) {
                    Column {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text("🏥", fontSize = 20.sp)
                            Spacer(modifier = Modifier.width(12.dp))
                            Text("Здоровье", fontWeight = FontWeight.Bold, color = Color(0xFF00897B))
                        }
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            "Вакцинирован, стерилизован, обработан от паразитов",
                            fontSize = 14.sp,
                            color = Color(0xFF00897B).copy(alpha = 0.8f)
                        )
                    }
                }

                Spacer(modifier = Modifier.height(24.dp))
                
                // Shelter Card
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White)
                ) {
                    Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                        Box(modifier = Modifier.size(48.dp).clip(CircleShape).background(Color(0xFFFDE9E4)), contentAlignment = Alignment.Center) {
                            Text("🏠")
                        }
                        Spacer(modifier = Modifier.width(16.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text("Приют \"Добрые сердца\"", fontWeight = FontWeight.Bold)
                            Text("Волонтёр: Анна М.", fontSize = 12.sp, color = Color.Gray)
                        }
                        Button(
                            onClick = {},
                            shape = RoundedCornerShape(12.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFF8A65))
                        ) {
                            Text("Связаться")
                        }
                    }
                }
                
                Spacer(modifier = Modifier.height(100.dp))
            }
        }

        // Bottom Button
        Button(
            onClick = {},
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(24.dp)
                .fillMaxWidth()
                .height(64.dp),
            shape = RoundedCornerShape(20.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFF8A65))
        ) {
            Text("🏠 Взять домой", fontSize = 18.sp, fontWeight = FontWeight.Bold)
        }
    }
}

@Composable
fun InfoCard(title: String, value: String, icon: String, modifier: Modifier) {
    Column(
        modifier = modifier
            .clip(RoundedCornerShape(16.dp))
            .background(Color.White)
            .padding(12.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(icon, fontSize = 20.sp)
        Spacer(modifier = Modifier.height(4.dp))
        Text(title, fontSize = 10.sp, color = Color.Gray)
        Text(value, fontSize = 14.sp, fontWeight = FontWeight.Bold)
    }
}
