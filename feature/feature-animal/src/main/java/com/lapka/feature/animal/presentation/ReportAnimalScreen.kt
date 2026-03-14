package com.lapka.feature.animal.presentation

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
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
fun ReportAnimalScreen() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFFFF7F5))
            .padding(24.dp)
    ) {
        Text("Сообщить о животном", fontSize = 28.sp, fontWeight = FontWeight.Bold)
        Text("Помогите нуждающемуся питомцу", color = Color.Gray)
        
        Spacer(modifier = Modifier.height(24.dp))
        
        // Progress bar mockup
        Row(modifier = Modifier.fillMaxWidth().height(4.dp)) {
            Box(modifier = Modifier.weight(1f).fillMaxHeight().background(Color(0xFFFF8A65)))
            Spacer(modifier = Modifier.width(4.dp))
            Box(modifier = Modifier.weight(1f).fillMaxHeight().background(Color.LightGray))
            Spacer(modifier = Modifier.width(4.dp))
            Box(modifier = Modifier.weight(1f).fillMaxHeight().background(Color.LightGray))
        }

        Spacer(modifier = Modifier.height(32.dp))

        // Upload Box
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White)
        ) {
            Column(modifier = Modifier.padding(24.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text("📷", fontSize = 18.sp)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Фото животного", fontWeight = FontWeight.Bold)
                }
                Spacer(modifier = Modifier.height(16.dp))
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(180.dp)
                        .clip(RoundedCornerShape(20.dp))
                        .border(1.dp, Color(0xFFFF8A65).copy(alpha = 0.3f), RoundedCornerShape(20.dp))
                        .background(Color(0xFFFDE9E4).copy(alpha = 0.1f)),
                    contentAlignment = Alignment.Center
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text("📷", fontSize = 40.sp)
                        Spacer(modifier = Modifier.height(12.dp))
                        Text("Нажмите для загрузки", color = Color(0xFFFF8A65), fontWeight = FontWeight.Bold)
                        Text("JPG, PNG до 10 МБ", fontSize = 12.sp, color = Color.Gray)
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Location Box
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White)
        ) {
            Column(modifier = Modifier.padding(20.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text("📍", fontSize = 18.sp)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Местоположение", fontWeight = FontWeight.Bold)
                }
                Spacer(modifier = Modifier.height(12.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    OutlinedTextField(
                        value = "",
                        onValueChange = {},
                        placeholder = { Text("Определить автоматически...", fontSize = 14.sp) },
                        modifier = Modifier.weight(1f),
                        shape = RoundedCornerShape(12.dp),
                        colors = OutlinedTextFieldDefaults.colors(unfocusedBorderColor = Color(0xFFF5F5F5))
                    )
                    Spacer(modifier = Modifier.width(12.dp))
                    Box(
                        modifier = Modifier.size(56.dp).clip(RoundedCornerShape(12.dp)).background(Color(0xFFFF8A65)),
                        contentAlignment = Alignment.Center
                    ) {
                        Text("📍", color = Color.White)
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Status Box
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White)
        ) {
            Column(modifier = Modifier.padding(20.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text("🏥", fontSize = 18.sp)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Состояние животного", fontWeight = FontWeight.Bold)
                }
                Spacer(modifier = Modifier.height(16.dp))
                
                StatusItem(text = "Здоров", icon = "✅", isSelected = true)
                Spacer(modifier = Modifier.height(12.dp))
                StatusItem(text = "Нужна помощь", icon = "⚠️", isSelected = false)
            }
        }
    }
}

@Composable
fun StatusItem(text: String, icon: String, isSelected: Boolean) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .background(if (isSelected) Color(0xFFE0F2F1) else Color(0xFFF5F5F5))
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier.size(24.dp).clip(RoundedCornerShape(4.dp)).background(if (isSelected) Color(0xFF00897B) else Color.LightGray),
            contentAlignment = Alignment.Center
        ) {
            if (isSelected) Text("✓", color = Color.White, fontSize = 12.sp)
        }
        Spacer(modifier = Modifier.width(16.dp))
        Text(text, color = if (isSelected) Color(0xFF00897B) else Color.Black, fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal)
    }
}
