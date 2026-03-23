package presentation;

import utils.DatabaseConnection;

import java.sql.*;
import java.util.Scanner;

public class BedManagement {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the id of the bed:");
		int inputId=Integer.parseInt(sc.nextLine());
		try(Connection conn = DatabaseConnection.openConnection()){
			String sql = "UPDATE Beds SET bed_status = ? WHERE bed_id = ?";

			PreparedStatement ps = conn.prepareStatement(sql);
			ps.setString(1, "Occupied");
			ps.setInt(2, inputId);

			int rowsAffected = ps.executeUpdate();

			if (rowsAffected > 0) {
				System.out.println("Cập nhật giường bệnh thành công!");
			} else {
				System.out.println("Mã giường không tồn tại!");
			}
			ps.close();
		} catch(SQLException e){
			System.err.println(e.getMessage());
		}
	}
}


/**
 * PHẦN 1 - PHÂN TÍCH
 *
 * Phương thức executeUpdate() trả về số dòng bị ảnh hưởng bởi câu lệnh SQL.
 *
 * Ý nghĩa:
 * - > 0  → Có ít nhất 1 dòng được cập nhật thành công
 * - = 0  → Không có dòng nào bị ảnh hưởng (thường do không tìm thấy dữ liệu)
 *
 * Trong bài này:
 * - Nếu bed_id không tồn tại → không có dòng nào được update → trả về 0
 *
 * Vì vậy có thể dùng giá trị này để kiểm tra:
 * → Nếu = 0 → thông báo "Mã giường không tồn tại"
 * → Nếu > 0 → cập nhật thành công
 */