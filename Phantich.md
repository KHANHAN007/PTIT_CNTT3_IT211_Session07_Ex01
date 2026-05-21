Việc chèn trực tiếp code đo thời gian bằng `System.currentTimeMillis()` vào đầu và cuối mỗi phương thức đã vi phạm nguyên tắc Separation of Concerns.

Cụ thể, phương thức `processPayment()` vốn chỉ nên tập trung xử lý nghiệp vụ thanh toán, nhưng lại bị trộn thêm logic ghi log hiệu năng. Điều này gây ra Code Tangling.

Ngoài ra, nếu nhiều phương thức đều phải đo thời gian theo cách thủ công, cùng một đoạn code sẽ bị lặp lại ở nhiều nơi. Đây là Code Duplication.

Giải pháp phù hợp là sử dụng AOP với `@Around Advice` để tách logic đo hiệu năng ra khỏi service. Nhờ đó code nghiệp vụ sạch hơn, dễ bảo trì hơn và có thể áp dụng tự động cho toàn bộ các phương thức trong tầng service.