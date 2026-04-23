# Phần 1 – Phân tích Transaction khi Hủy đơn

## Vì sao không có Transaction lại gây lỗi?

Flow hiện tại:

1. Lấy Order
2. setStatus("CANCELLED")
3. session.update(order)
4. Lấy Product
5. Bị lỗi (product null hoặc lỗi khác)

---

## Điều gì xảy ra?

Do không có Transaction:

- Hibernate có thể auto flush
- Order đã bị update thành "CANCELLED"

Nhưng:

- Product chưa được hoàn kho

---

## Hậu quả

- Đơn hàng bị hủy
- Nhưng số lượng trong kho KHÔNG tăng lại

→ Sai lệch tồn kho  
→ Thiếu hàng ảo  
→ Báo cáo sai → thiệt hại kinh doanh

---

## Kết luận

Không có Transaction:

- Các bước chạy rời rạc
- Không rollback được khi lỗi
- Dữ liệu mất tính toàn vẹn (inconsistent)