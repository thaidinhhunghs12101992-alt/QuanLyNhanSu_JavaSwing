# Project Java Swing: Quản lý Nhân sự

## 1. Mô tả
Đây là chương trình quản lý nhân sự viết bằng Java Swing, phù hợp cho đồ án môn Lập trình hướng đối tượng.

Chức năng chính:
- Đăng nhập hệ thống.
- Quản lý nhân viên: thêm, sửa, xóa, tìm kiếm.
- Xem danh sách phòng ban.
- Xem danh sách chức vụ.
- Chấm công theo tháng/năm.
- Tính lương theo lương cơ bản, hệ số lương, phụ cấp, tăng ca và ngày nghỉ.
- Thống kê số lượng nhân viên theo phòng ban.
- Lưu dữ liệu bằng file CSV trong thư mục `data`.

## 2. Tài khoản đăng nhập mẫu

| Tài khoản | Mật khẩu | Quyền |
|---|---|---|
| admin | 123456 | ADMIN |
| hr | 123456 | HR |
| user | 123456 | EMPLOYEE |

## 3. Cấu trúc thư mục

```text
QLNhanSu/
├── src/
│   └── com/qlns/
│       ├── Main.java
│       ├── model/
│       │   ├── Employee.java
│       │   ├── Department.java
│       │   ├── Position.java
│       │   ├── Attendance.java
│       │   └── UserAccount.java
│       ├── data/
│       │   └── DataStore.java
│       └── ui/
│           ├── LoginFrame.java
│           ├── MainFrame.java
│           ├── EmployeePanel.java
│           ├── DepartmentPanel.java
│           ├── PositionPanel.java
│           ├── AttendancePanel.java
│           ├── SalaryPanel.java
│           └── ReportPanel.java
├── data/
├── run.bat
├── run.sh
└── README.md
```

## 4. Hướng dẫn chạy trên Windows

### Cách 1: Chạy nhanh bằng file `run.bat`
1. Cài JDK 8 trở lên.
2. Giải nén file ZIP.
3. Mở thư mục `QLNhanSu`.
4. Nhấp đôi vào file `run.bat`.
5. Đăng nhập bằng tài khoản:
   - Username: `admin`
   - Password: `123456`

### Cách 2: Chạy bằng CMD
Mở CMD tại thư mục `QLNhanSu`, chạy:

```bat
javac -encoding UTF-8 -d out src\com\qlns\Main.java src\com\qlns\model\*.java src\com\qlns\data\*.java src\com\qlns\ui\*.java
java -cp out com.qlns.Main
```

## 5. Hướng dẫn chạy trên macOS/Linux

Mở Terminal tại thư mục `QLNhanSu`, chạy:

```bash
chmod +x run.sh
./run.sh
```

## 6. Hướng dẫn mở bằng Visual Studio Code

1. Cài Visual Studio Code.
2. Cài Extension Pack for Java.
3. Mở thư mục `QLNhanSu` bằng VS Code.
4. Mở file `src/com/qlns/Main.java`.
5. Bấm nút Run.

## 7. Hướng dẫn mở bằng NetBeans

1. Mở NetBeans.
2. Chọn File > New Project > Java with Ant > Java Application.
3. Tạo project rỗng.
4. Copy thư mục `src/com` vào thư mục `src` của project NetBeans.
5. Copy thư mục `data` vào thư mục gốc project.
6. Chạy class `com.qlns.Main`.

## 8. Công thức tính lương

```text
Tổng lương = Lương cơ bản × Hệ số lương
           + Phụ cấp
           + Giờ tăng ca × 50,000
           - Ngày nghỉ × 200,000
```

## 9. Gợi ý thuyết trình

Khi báo cáo, có thể trình bày theo thứ tự:
1. Lý do chọn đề tài.
2. Chức năng hệ thống.
3. Phân tích lớp đối tượng.
4. Cấu trúc dữ liệu lưu trữ.
5. Demo đăng nhập.
6. Demo thêm/sửa/xóa nhân viên.
7. Demo chấm công và tính lương.
8. Kết luận và hướng phát triển.

## Cập nhật bản sửa

- Cho phép tự nhập `Phòng ban` và `Công việc/Chức vụ` trong tab Nhân viên.
- Tự lưu phòng ban/chức vụ mới vào file CSV.
- Sửa tab Tính lương để hiển thị đầy đủ số tiền lớn hơn 10,000,000.
- Hiển thị cả nhân viên chưa có dữ liệu chấm công trong tháng.

### Lưu ý

Nếu tự nhập chức vụ mới, hệ số lương mặc định là `1.0`, phụ cấp là `0`. Muốn đổi thì mở file `data/positions.csv` và sửa dòng tương ứng.
