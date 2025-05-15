Website saletoy được xây dự để giúp người dụng kết nối với nhau
Công nghệ: java, mysql
thư viện: spring
Phiên bản:  jdk 17

Ứng dụng yêu cầu người dùng phải dùng mail của cá nhân, có xác thực mail thông qua hình thức otp để tránh việc người dùng tạo nhiều tk clone dải cv hoặc spam

Ứng dụng có giao diện dễ sử dụng, dễ tiếp cận tới nhiều lứa tuổi

có tích hợp chat bot AI giúp giải đáp mọi thắc mắc, cũng như hỗ trợ viết cv

ngoài ra Ứng dụng còn hoạt động như 1 trang mạng xã hội, mn có thể viết blog,  đánh giá, cmt, trao đổi thông tin với nhau, có thể theo dõi và nhắn tin realtime

Yêu cầu commit cấu trúc :"ten+talk và sprin đang làm" để quản lý tốt hơn

Dự án tốt nghiệp

nhiệm vụ 

+ phân quyền: “admin. user, saler”
+ role admin:
	+ Quản Lý Bài Viết
		+ Thêm Sửa Xoá Bài Viết 👍🏻
	+ Quản Lý Sản Phẩm
		+ Quản Lý Doanh Mục
			+ Thêm Sửa Xoá Doanh Mục (Thêm được doanh mục, sửa xoá được doanh mục (xoá dung mục cập nhập product bị lỗi xoá null 2 giá trị))
		+ Quản Lý Sản Phẩm
			+ Thêm sửa xoá thống kê (Làm Thêm mã vạch cho nhân viên bán hàng) (Thêm được product bằng cách thử công và bằng cách thêm danh sách + file csv chưa thêm được ảnh) sửa xoá đc sp 👍🏻
	+ Quản Lý Khách hàng
		+ Xem được danh sách khách hàng (Không sửa, không xoá được)
		+ Xem danh sách khách hàng cứng (list khách quen)
	+ Quản Lý Nhân Viên
		+ Quản lý nhân viên (nhân viên thử việc và nhân viên chính thức)(Thêm sửa xoá nhân viên)
		+ Quản lý ca và lịch làm
		+ Quản lý lương nhân viên(Tính theo giờ, nhân viên thử việc là 18k/h. Nhân Viên Chính Thực là 22k/h)Tổng kết Lương nhân viên theo tháng, Danh sách nhân viên ưu tú (Nhân Viên Chăm chỉ có nhiều giờ làm)
	+ Quản Lý Doanh Thu
		+ Quản Lý nguồn tiền (Hoá đơn, Thống kê theo ca (Nhân Viên bán hàng sẽ đóng ca và mình sẽ thống kê được trong ca), Trong ngày, Trong tuần, tháng và năm)
		+ Quản lý quyết toàn thuế (Thống kê theo năm (bám sát luật làm))
	+ Quản Lý đơn hàng
		+ Nhận được thông báo đơn hàng mới với khachs hàng bán online (Tiếp nhận và sử lý đơn hàng, vận chuyển ….)
	+ Quản Lý voucher và sự kiện
		+ Quản lý voucher (Dự kiến theo số tiền mà quản lý đưa ra. Ví dụ 500k, thì đc 500 voucher 1k, 100 voucher 5k, và 50 voucher 10k, sp mình chỉ có giá lanh quanh từ 1-20k)
		+ Quản lý nhiệm vụ để có thể nhận voucher (Có thể hiển thị ngay ở banner hoặc là xem sản phẩm nhận voucher)
	+ Quản Lý Game (Mở Rộng)
		+ Có thể cho khách hàng chơi game nhận voucher
	+ role user
		+ bán hàng: Thêm sp vào giỏ hàng (Có thể xoá hoặc đổi số lượng, quản lý được giỏ hàng đại khái là vậy) ->  thanh toán 
			+ Thanh Toán onl (CK) (Việt qr)
			+ Thanh toàn khi nhận hàng (Chỉ cần điền thông tin nơi nhận + sdt, + họ tên là đc)		
		+ Đọc bài viết (Đánh giá và bl đc bài viết) 👍🏻
		+ Chơi game nhận voucher ,..

	+ Role sale
		+ Bán hàng tại quầy (Doanh sách sp -> Chọn sp tương ứng khách muốn mua (Có thể làm quét mã vạch) thanh toán thi nhập thông tin khách hàng (Có thể tính điểm chẳng hạn, hoặc là đơn giản chỉ lưu khách hàng thôi), nhận tiền, hoàn tất in hoá đơn đưa khách )
		+ Quản lý doanh thu theo trong ca (Ko đc thay đổi gì cả, được xem và gửi báo cáo thôi)
	

em xin chân thành cảm ơn

Cường dev java 
