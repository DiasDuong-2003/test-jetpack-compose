package com.eco.myapplication.ui.screens.home

// Định nghĩa tất cả các hành động (Action/Event) có thể xảy ra ở màn hình này
// Thay vì hàng tá hàm truyền vào, ta gom nó thành duy nhất 1 "loại hành động"
sealed interface HomeUiAction {
    object OnNavigateToDetail : HomeUiAction               // Sự kiện 1: Bấm nút Chuyển màn hình
    object OnBuyCoffeeClick : HomeUiAction                 // Sự kiện 2: Bấm nút Mua cà phê
    data class OnShowToast(val msg: String) : HomeUiAction // Sự kiện 3: Bấm nút truyền kèm theo chuỗi chữ
}
