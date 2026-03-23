package utils;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {
	private final static String DRIVER= "com.mysql.cj.jdbc.Driver";
	private final static String URL = "jdbc:mysql://localhost:3306/hospital?createDatabaseIfNotExist=true";
	private final static String USERNAME = "root";
	private final static String PASSWORD = "123456";

	public static Connection openConnection() {
		Connection con= null;
		try {
			Class.forName(DRIVER);
			con=DriverManager.getConnection(URL, USERNAME, PASSWORD);
		} catch (ClassNotFoundException | SQLException e) {
			System.out.println(e.getMessage());
		}
		return con;
	}
}

/**
 * Bài 01
 * PHẦN 1 - PHÂN TÍCH
 *
 * Phương thức openConnection() tạo ra Connection mỗi lần được gọi nhưng
 * không có cơ chế đóng hoặc quản lý tập trung.
 *
 * Điều này gây ra các vấn đề:
 * 1. Rò rỉ tài nguyên: Connection mở liên tục nhưng không được đóng.
 * 2. Hết số lượng kết nối của Database sau một thời gian chạy.
 * 3. Hệ thống bị treo và xuất hiện lỗi: "Communications link failure".
 *
 * Trong hệ thống bệnh viện (cần hoạt động 24/7), lỗi này rất nguy hiểm vì
 * có thể làm hệ thống không truy xuất được hồ sơ bệnh nhân.
 *
 * Vì vậy cần đảm bảo mọi truy vấn đều phải đóng Connection sau khi sử dụng.
 */

