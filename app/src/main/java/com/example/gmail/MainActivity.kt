package com.example.gmail

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.gmail.databinding.ActivityMainBinding // Import lớp binding

/**
 * Màn hình chính của ứng dụng, hiển thị danh sách các email.
 */
class MainActivity : AppCompatActivity() {

    // Khai báo biến binding để truy cập các view trong layout một cách an toàn và hiệu quả.
    private lateinit var binding: ActivityMainBinding

    // Adapter để quản lý dữ liệu và hiển thị lên RecyclerView.
    private lateinit var emailAdapter: EmailAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Inflate layout bằng View Binding.
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Thiết lập RecyclerView.
        setupRecyclerView()

        // Thiết lập các sự kiện click.
        setupClickListeners()
    }

    /**
     * Khởi tạo và cấu hình cho RecyclerView.
     */
    private fun setupRecyclerView() {
        // Lấy danh sách email mẫu từ lớp SampleData đã được tách riêng.
        val emailList = SampleData.getSampleEmails()

        // Khởi tạo adapter với dữ liệu và các hành động callback.
        emailAdapter = EmailAdapter(
            emailList,
            onItemClick = { email ->
                // Xử lý khi người dùng click vào một email.
                showToast("Mở email từ: ${email.sender}")
            },
            onStarClick = { position ->
                // Xử lý khi người dùng click vào ngôi sao.
                emailAdapter.toggleStar(position)
            }
        )

        // Cấu hình RecyclerView.
        binding.recyclerView.apply {
            layoutManager = LinearLayoutManager(this@MainActivity)
            adapter = emailAdapter
        }
    }

    /**
     * Thiết lập các sự kiện onClick cho các view khác trong layout.
     */
    private fun setupClickListeners() {
        // Xử lý sự kiện click cho FloatingActionButton (nút soạn thư).
        binding.fabCompose.setOnClickListener {
            showToast("Soạn email mới")
        }
    }

    /**
     * Hàm tiện ích để hiển thị thông báo Toast.
     * @param message Nội dung thông báo cần hiển thị.
     */
    private fun showToast(message: String) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
    }
}