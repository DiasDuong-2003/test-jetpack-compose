package com.eco.myapplication.ui.screens.detail

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.eco.myapplication.ui.theme.MyApplicationTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetailScreen(onNavigateBack: () -> Unit, modifier: Modifier = Modifier) {
    // List từ khoá để làm danh sách cuộn ngang
    val tagList = listOf("Jetpack", "Compose", "LazyRow", "Siêu Tốc", "Đẹp Trai", "XML is Dead")

    Scaffold(
        modifier = modifier.fillMaxSize(),
        topBar = {
            TopAppBar(title = { Text("Siêu Năng Lực (Màn 2)") })
        }
    ) { innerPadding ->
        Column(modifier = Modifier.padding(innerPadding).padding(24.dp)) {

            // ----------------------------------------
            // 1. VÍ DỤ VỀ BOX CHỒNG ĐÈ (Tương đương FrameLayout)
            // ----------------------------------------
            Text(text = "1. Box (Đè nhau như FrameLayout)", fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(16.dp))

            // Hộp gốc hình vuông
            Box(
                contentAlignment = Alignment.BottomEnd, // Vứt các phần tử con của nó vào góc dưới bên phải
                modifier = Modifier
                    .size(120.dp)
                    .background(Color.LightGray, shape = CircleShape)
            ) {
                // Nội dung chính: Mặt cười
                Text(
                    text = "🤖",
                    fontSize = 50.sp,
                    modifier = Modifier.align(Alignment.Center) // Cục này được ép nằm riêng ở tâm
                )

                // Cục thẻ "Online xanh lá" nằm đè ở góc phải
                Box(
                    modifier = Modifier
                        .size(32.dp)
                        .background(Color.Green, shape = CircleShape)
                )
            }

            Spacer(modifier = Modifier.height(50.dp))

            // ----------------------------------------
            // 2. VÍ DỤ LÀM TÍNH NĂNG RECYCLER-VIEW CUỘN NGANG
            // ----------------------------------------
            Text(text = "2. LazyRow (Cuộn ngang cực dễ)", fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(16.dp))

            // Cuộn ngang tự động cấu trúc ViewHolder
            LazyRow {
                items(tagList) { tag ->
                    // Thẻ tag Item
                    Card(
                        modifier = Modifier.padding(end = 12.dp),
                        colors = CardDefaults.cardColors(containerColor = Color(0xFFE2E8F0))
                    ) {
                        Text(
                            text = "#$tag",
                            modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
                            color = Color.Black
                        )
                    }
                }
            }

            Text(
                text = "Hello",
                modifier = Modifier
                    .padding(16.dp)              // margin
                    .background(Color.Blue)      // background
                    .padding(8.dp)               // padding
            )

            Spacer(modifier = Modifier.weight(1f)) // Khoảng trống tự co giãn để "ép" nút Button xuống đáy màn hình

            Button(
                onClick = onNavigateBack,
                modifier = Modifier.padding(top = 16.dp)
            ) {
                Text(text = "👈 Quay lại màn trước")

            }
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun DetailScreenPreview() {
    MyApplicationTheme {
        DetailScreen(onNavigateBack = {})
    }
}
