package com.example.gmail

/**
 * Lớp dữ liệu (Data Class) đại diện cho một đối tượng email.
 * Nó chứa tất cả các thuộc tính cần thiết để hiển thị một email trong danh sách.
 *
 * @param sender Người gửi email.
 * @param subject Tiêu đề của email.
 * @param preview Một đoạn xem trước ngắn của nội dung email.
 * @param time Thời gian nhận email (ví dụ: "12:34 PM").
 * @param isStarred Trạng thái email có được đánh dấu sao hay không (mặc định là false).
 * @param avatarColor Màu nền cho avatar (được biểu diễn bằng một giá trị Int).
 */
data class Email(
    val sender: String,
    val subject: String,
    val preview: String,
    val time: String,
    val isStarred: Boolean = false,
    val avatarColor: Int
)
