package presentation;

import utils.DatabaseConnection;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class GetMedicine {
	public static void main(String[] args) {
		try(Connection con = DatabaseConnection.openConnection()){
			Statement stmt=con.createStatement();
			ResultSet rs = stmt.executeQuery("SELECT medicine_name, stock FROM Pharmacy");

			if (!rs.isBeforeFirst()) {
				System.out.println("Danh sách thuốc trống!");
			} else {
				while (rs.next()) {
					System.out.println(
							"Thuốc: " + rs.getString("medicine_name") +
									" | Số lượng: " + rs.getInt("stock")
					);
				}
			}
			rs.close();
			stmt.close();
		} catch(SQLException e){
			System.err.println(e.getMessage());
		}
	}
}

/**
 * Bài 02
 * PHẦN 1 - PHÂN TÍCH
 *
 * Đoạn code dùng if(rs.next()) chỉ kiểm tra và lấy duy nhất 1 dòng dữ liệu đầu tiên.
 *
 * Trong khi yêu cầu là "in danh sách", tức là phải duyệt toàn bộ các dòng trong ResultSet.
 *
 * Cơ chế của ResultSet:
 * - Ban đầu con trỏ nằm trước dòng đầu tiên.
 * - Mỗi lần gọi next():
 *    + Nếu còn dữ liệu → di chuyển xuống dòng tiếp theo và trả về true
 *    + Nếu hết dữ liệu → trả về false
 *
 * Vì dùng if nên:
 * → Chỉ chạy 1 lần → chỉ in 1 thuốc
 *
 * Kết luận:
 * → Phải dùng vòng lặp while(rs.next()) để duyệt hết dữ liệu.
 */