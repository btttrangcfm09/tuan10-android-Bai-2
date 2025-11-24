package com.example.gmail

import android.graphics.drawable.GradientDrawable
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.gmail.databinding.ItemEmailBinding // Import lớp binding cho item layout

/**
 * Adapter cho RecyclerView, chịu trách nhiệm hiển thị danh sách các email.
 *
 * @param emailList Danh sách các email sẽ được hiển thị.
 * @param onItemClick Callback được gọi khi người dùng click vào một item email.
 * @param onStarClick Callback được gọi khi người dùng click vào icon ngôi sao.
 */
class EmailAdapter(
    private val emailList: MutableList<Email>,
    private val onItemClick: (Email) -> Unit,
    private val onStarClick: (Int) -> Unit
) : RecyclerView.Adapter<EmailAdapter.EmailViewHolder>() {

    /**
     * ViewHolder chứa các view của một item email.
     * Sử dụng View Binding (ItemEmailBinding) để truy cập view một cách an toàn.
     */
    inner class EmailViewHolder(private val binding: ItemEmailBinding) : RecyclerView.ViewHolder(binding.root) {

        // init block được gọi một lần duy nhất khi ViewHolder được tạo.
        // Đây là nơi tốt nhất để thiết lập các click listener để tối ưu hiệu năng.
        init {
            binding.root.setOnClickListener {
                // Sử dụng bindingAdapterPosition để lấy vị trí an toàn.
                val position = bindingAdapterPosition
                if (position != RecyclerView.NO_POSITION) {
                    onItemClick(emailList[position])
                }
            }

            binding.ivStar.setOnClickListener {
                val position = bindingAdapterPosition
                if (position != RecyclerView.NO_POSITION) {
                    onStarClick(position)
                }
            }
        }

        /**
         * Gán dữ liệu từ một đối tượng Email vào các view của ViewHolder.
         * @param email Đối tượng email chứa dữ liệu cần hiển thị.
         */
        fun bind(email: Email) {
            // Sử dụng binding để truy cập các view.
            binding.tvSender.text = email.sender
            binding.tvSubject.text = email.subject
            binding.tvPreview.text = email.preview
            binding.tvTime.text = email.time

            // Cập nhật trạng thái của ngôi sao.
            val starIcon = if (email.isStarred) {
                android.R.drawable.star_big_on
            } else {
                android.R.drawable.star_big_off
            }
            binding.ivStar.setImageResource(starIcon)

            // Cấu hình cho avatar.
            setupAvatar(email)
        }

        private fun setupAvatar(email: Email) {
            // Lấy chữ cái đầu của người gửi để hiển thị trên avatar.
            binding.tvAvatar.text = email.sender.firstOrNull()?.uppercase() ?: "?"

            // Thay đổi màu nền của avatar.
            // Dùng mutate() để đảm bảo rằng chúng ta đang thay đổi một bản sao của drawable,
            // không ảnh hưởng đến các item khác đang dùng chung drawable đó.
            val background = binding.tvAvatar.background.mutate() as GradientDrawable
            background.setColor(email.avatarColor)
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): EmailViewHolder {
        // Inflate layout sử dụng View Binding.
        val binding = ItemEmailBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return EmailViewHolder(binding)
    }

    override fun onBindViewHolder(holder: EmailViewHolder, position: Int) {
        // Lấy email tại vị trí hiện tại và gọi hàm bind để hiển thị dữ liệu.
        holder.bind(emailList[position])
    }

    override fun getItemCount(): Int = emailList.size

    /**
     * Thay đổi trạng thái (đánh dấu/bỏ đánh dấu) của một email.
     * @param position Vị trí của email trong danh sách.
     */
    fun toggleStar(position: Int) {
        // Lấy email hiện tại.
        val email = emailList[position]
        // Tạo một bản sao của email với trạng thái isStarred được đảo ngược.
        // Sử dụng .copy() giúp đảm bảo tính bất biến (immutability), là một practice tốt.
        emailList[position] = email.copy(isStarred = !email.isStarred)
        // Thông báo cho adapter rằng item tại vị trí này đã thay đổi để vẽ lại giao diện.
        notifyItemChanged(position)
    }
}
