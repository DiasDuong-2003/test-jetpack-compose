package com.eco.myapplication.ui.screens.home

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.eco.myapplication.ui.theme.MyApplicationTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(onAction: (HomeUiAction) -> Unit, modifier: Modifier = Modifier) {
    // 1. DỮ LIỆU GIẢ: Thay vì phải khởi tạo List trong Adapter loằng ngoằng, ta gom ngay đây
    val usersList = listOf("Hải Lê", "Tuấn Anh", "Mai Phương", "Quốc Đạt", "Cẩm Ly", "Ánh Bình", "Hoàng Bách", "Trọng Khang", "Trần Dần", "Hiếu PC")

    Scaffold(
        modifier = modifier.fillMaxSize(),
        topBar = {
            TopAppBar(title = { Text("Danh Bạ (LazyColumn)") })
        }
    ) { innerPadding ->
        
        // 2. LAZYCOLUMN: Đóng vai trò chính là RecyclerView 
        LazyColumn(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize(),
            contentPadding = PaddingValues(16.dp) // Căn lề lọt lòng cho toàn bộ danh sách
        ) {
            
            // Hàm "item {}" lẻ này tì dùng để thêm 1 View cố định (như Header)
            item {
                Column(modifier = Modifier.padding(bottom = 24.dp)) {
                    Text(text = "Bạn có tin toàn bộ đống này nhẹ hơn XML Adapter không?", fontWeight = FontWeight.Bold)
                    
                    Button(
                        onClick = { onAction(HomeUiAction.OnNavigateToDetail) },
                        modifier = Modifier.padding(top = 16.dp)
                    ) {
                        Text(text = "Sang màn 2 thử LazyRow & Box 👉")
                    }
                }
            }

            // 3. Tương đương hàm onBindViewHolder()
            // Lệnh items() sẽ lặp qua mảng usersList và tự động tạo ra Giao Diện cho từng phần tử
            items(usersList) { userName ->
                
                // Đây chính là hàm được tách ra, đóng vai trò như file item_user.xml
                UserItemCard(
                    name = userName,
                    onClick = { 
                        onAction(HomeUiAction.OnShowToast("Đang gọi cho: $userName...")) 
                    }
                )
                
            }
        }
    }
}

// ============================================
// ĐÂY TƯƠNG ĐƯƠNG VỚI FILE item_layout.xml VÀ VIEWHOLDER 
// ============================================
@Composable
fun UserItemCard(name: String, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp)
            // Lệnh .clickable thay thế cho view.setOnClickListener()
            .clickable { onClick() }, 
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(modifier = Modifier.padding(16.dp)) {
            Text(text = "👤", modifier = Modifier.padding(end = 16.dp))
            Text(text = name, fontWeight = FontWeight.Medium)
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun HomeScreenPreview() {
    MyApplicationTheme {
        HomeScreen(onAction = {})
    }
}
