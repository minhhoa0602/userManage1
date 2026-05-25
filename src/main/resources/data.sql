use usermanager;
-- Thêm dữ liệu mẫu cho bảng departments trước
INSERT INTO departments (name, created_date) VALUES
 ('IT Department', NOW()),
 ('Human Resources', NOW()),
 ('Sales', NOW()),
 ('Marketing', NOW());

-- Thêm dữ liệu mẫu cho bảng users sau
-- Giả sử ID của các departments vừa tạo lần lượt là 1, 2, 3, 4
INSERT INTO users (username, password, first_name, last_name, role, department_id) VALUES
('admin_nguyen', '123456', 'Nguyen', 'Van A', 'ADMIN', 1),
('manager_hr', '123456', 'Tran', 'Thi B', 'MANAGER', 2),
('manager_sales', '123456', 'Le', 'Van C', 'MANAGER', 3),
('dev_tuan', '123456', 'Pham', 'Tuan', 'EMPLOYEE', 1),
('dev_hoa', '123456', 'Vu', 'Hoa', 'EMPLOYEE', 1),
('hr_staff1', '123456', 'Ngo', 'Thi D', 'EMPLOYEE', 2),
('sales_staff1', '123456', 'Doanh', 'Quang', 'EMPLOYEE', 3),
('marketing_staff', '123456', 'Bui', 'Thi E', 'EMPLOYEE', 4);

COMMIT;
SELECT *
from departments;

SELECT COUNT(*) FROM departments;