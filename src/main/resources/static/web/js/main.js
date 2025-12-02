document.addEventListener('DOMContentLoaded', function() {
    const dropdownToggle = document.getElementById('dropdownGiftToggle');
    const dropdownMenu = document.getElementById('dropdownGiftMenu');

    if (dropdownToggle && dropdownMenu) {
        // Xử lý khi click vào nút "Tặng Quà Gì?"
        dropdownToggle.addEventListener('click', function(event) {
            event.preventDefault(); // Ngăn chặn hành vi mặc định của thẻ 'a' (chuyển hướng)
            dropdownMenu.classList.toggle('show'); // Thêm/bỏ class 'show' để hiển thị/ẩn menu
            // Cập nhật trạng thái aria-expanded cho khả năng truy cập
            const isExpanded = dropdownMenu.classList.contains('show');
            dropdownToggle.setAttribute('aria-expanded', isExpanded);
        });

        // Xử lý khi click ra ngoài để đóng dropdown
        document.addEventListener('click', function(event) {
            // Kiểm tra xem vị trí click có phải là nút toggle hoặc bên trong menu không
            if (!dropdownToggle.contains(event.target) && !dropdownMenu.contains(event.target)) {
                // Nếu không, và menu đang hiển thị, thì ẩn menu
                if (dropdownMenu.classList.contains('show')) {
                    dropdownMenu.classList.remove('show');
                    dropdownToggle.setAttribute('aria-expanded', 'false');
                }
            }
        });
    }
});