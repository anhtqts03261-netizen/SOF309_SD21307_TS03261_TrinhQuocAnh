-- Chạy thủ công trên DB thử đã có schema. Không xóa DB và không đổi tài khoản hiện có.
-- Mật khẩu hai tài khoản: Admin123!. qa_unknown_w4 phải không tồn tại.
USE QLNHAHANG_SmartRestaurant;
GO
IF NOT EXISTS (SELECT 1 FROM dbo.Users WHERE Username='qa_admin_w4')
 INSERT INTO dbo.Users(Username,Password,FullName,Email,Phone,Role,IsActive)
 VALUES ('qa_admin_w4','Admin123!',N'QA Admin Tuan 4','qa_admin_w4@example.com','0990000401','ADMIN',1);
IF NOT EXISTS (SELECT 1 FROM dbo.Users WHERE Username='qa_locked_w4')
 INSERT INTO dbo.Users(Username,Password,FullName,Email,Phone,Role,IsActive)
 VALUES ('qa_locked_w4','Admin123!',N'QA Locked Tuan 4','qa_locked_w4@example.com','0990000402','ADMIN',0);
GO
