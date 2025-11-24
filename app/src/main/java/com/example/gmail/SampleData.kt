package com.example.gmail

import android.graphics.Color

/**
 * Cung cấp dữ liệu mẫu cho ứng dụng.
 * Sử dụng 'object' để tạo ra một singleton, giúp truy cập dữ liệu một cách nhất quán
 * từ bất kỳ đâu trong ứng dụng mà không cần tạo instance.
 */
object SampleData {

    /**
     * Trả về một danh sách các email mẫu.
     * @return Một MutableList các đối tượng Email.
     */
    fun getSampleEmails(): MutableList<Email> {
        return mutableListOf(
            Email(
                sender = "Edurila.com",
                subject = "$19 Only (First 10 spots) - Bestselling...",
                preview = "Are you looking to Learn Web Designin...",
                time = "12:34 PM",
                avatarColor = Color.parseColor("#4CAF50")
            ),
            Email(
                sender = "Chris Abad",
                subject = "Help make Campaign Monitor better",
                preview = "Let us know your thoughts! No Images...",
                time = "11:22 AM",
                avatarColor = Color.parseColor("#FF5722")
            ),
            Email(
                sender = "Tuto.com",
                subject = "8h de formation gratuite et les nouvea...",
                preview = "Photoshop, SEO, Blender, CSS, WordPre...",
                time = "11:04 AM",
                avatarColor = Color.parseColor("#8BC34A")
            ),
            Email(
                sender = "support",
                subject = "Société Ovh : suivi de vos services - hp...",
                preview = "SAS OVH - http://www.ovh.com 2 rue K...",
                time = "10:26 AM",
                avatarColor = Color.parseColor("#607D8B")
            ),
            Email(
                sender = "Matt from Ionic",
                subject = "The New Ionic Creator Is Here!",
                preview = "Announcing the all-new Creator, build...",
                time = "9:15 AM",
                avatarColor = Color.parseColor("#9C27B0")
            ),
            Email(
                sender = "GitHub",
                subject = "Your daily digest",
                preview = "Here's what happened in your reposito...",
                time = "8:30 AM",
                isStarred = true, // Email này được đánh dấu sao
                avatarColor = Color.parseColor("#2196F3")
            ),
            Email(
                sender = "Stack Overflow",
                subject = "New questions tagged with kotlin",
                preview = "5 new questions about Kotlin programm...",
                time = "7:45 AM",
                avatarColor = Color.parseColor("#FF9800")
            ),
            Email(
                sender = "LinkedIn",
                subject = "You have 3 new messages",
                preview = "Connect with professionals in your in...",
                time = "Yesterday",
                avatarColor = Color.parseColor("#0077B5")
            ),
            Email(
                sender = "Amazon",
                subject = "Your order has been shipped",
                preview = "Track your package: Your order #123-4...",
                time = "Yesterday",
                isStarred = true, // Email này được đánh dấu sao
                avatarColor = Color.parseColor("#FF9900")
            ),
            Email(
                sender = "Netflix",
                subject = "New releases this week",
                preview = "Check out what's new on Netflix this...",
                time = "2 days ago",
                avatarColor = Color.parseColor("#E50914")
            )
        )
    }
}
