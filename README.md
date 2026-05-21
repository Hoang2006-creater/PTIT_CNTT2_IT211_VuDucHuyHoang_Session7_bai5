Thiết kế luồng phân lớp xử lý
Controller

Nhận request từ client.

Gọi trực tiếp vào Service.

Không chứa logic kiểm tra, không try-catch lồng nhau.

Service

Chỉ giữ lại logic cốt lõi: cập nhật giao dịch.

Không chứa kiểm tra số âm, địa chỉ ví, hay giao dịch lớn.

AOP (Aspect)

Kiểm tra dữ liệu đầu vào: số tiền âm, địa chỉ ví ngắn.

Chặn giao dịch > 10,000 USD bằng cách ném HighRiskException.

Ghi log chi tiết giao dịch và lỗi.

GlobalExceptionHandler (@RestControllerAdvice)

Gom toàn bộ exception thành JSON chuẩn {status:400, message:"..."}.

Không để lộ stacktrace ra ngoài.