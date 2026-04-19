## Phần 1 - Giải pháp

### Giải pháp 1: Input hidden (Client)

* Dữ liệu được lưu trong các thẻ:

  ```html
  <input type="hidden" name="..." value="...">
  ```
* Mỗi lần submit form → gửi lại server
* Server trả về bước tiếp theo kèm hidden để giữ dữ liệu

---

### Giải pháp 2: @SessionAttributes (Server)

* Khai báo:

  ```java
  @SessionAttributes("seller")
  ```
* Dữ liệu được lưu trong Session
* Qua các bước chỉ cần dùng lại object
* Bước cuối mới lưu DB

---

## Phần 2 - So sánh

| Tiêu chí    | Input hidden                   | SessionAttributes       |
| ----------- | ------------------------------ | ----------------------- |
| Bảo mật     | Thấp (có thể F12 sửa)          | Cao (lưu server)        |
| Độ phức tạp | Cao (phải truyền qua nhiều bước) | Thấp                    |
| RAM Server  | Không tốn                      | Có thể tốn nếu nhiều user |

---

## Kết luận

→ Chọn **@SessionAttributes** vì bảo mật tốt hơn và dễ code hơn
→ Cần thêm bước dọn Session để tránh tràn RAM
