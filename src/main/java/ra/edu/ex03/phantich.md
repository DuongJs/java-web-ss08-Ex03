## 1. Xác định đầu vào và đầu ra
- **Input:** Thuộc tính `withdrawAmount` dạng số, nhận từ phía client qua API. Trong bối cảnh tài chính nên ưu tiên `Long` hoặc `BigDecimal` để tránh sai số kiểu `Double`.
- **Output:** Trả về `true` nếu hợp lệ để tiếp tục xử lý nghiệp vụ, hoặc `false` nếu không hợp lệ và phản hồi 400 Bad Request với thông điệp phù hợp.

## 2. Hướng xử lý bằng Custom Annotation
Để giữ Controller gọn và tách riêng phần validation, giải pháp là kết hợp annotation có sẵn với annotation tự định nghĩa:
- **Điều kiện số tiền tối thiểu (>= 50.000) và chặn số âm:** Dùng `@Min(50000)`.
- **Điều kiện bắt buộc nhập giá trị:** Dùng `@NotNull`.
- **Điều kiện chia hết cho 10.000:** Tạo annotation riêng `@DivisibleByTenThousand` để kiểm tra duy nhất quy tắc này.

## 3. Pseudocode cho validator

Best practice trong Bean Validation là validator tùy chỉnh nên trả về `true` khi gặp `null`, để phần bắt buộc dữ liệu do `@NotNull` chịu trách nhiệm. Cách này giúp từng annotation độc lập và dễ tái sử dụng.

**Mã giả:**
```text
BẮT ĐẦU Validator(withdrawAmount)

    NẾU withdrawAmount == null THÌ
        TRẢ VỀ true

    NẾU withdrawAmount % 10000 == 0 THÌ
        TRẢ VỀ true
    NGƯỢC LẠI
        TRẢ VỀ false

KẾT THÚC