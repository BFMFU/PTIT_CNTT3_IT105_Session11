package presentation;

import utils.DatabaseConnection;

import java.sql.*;
import java.util.Scanner;

public class SQLInjection {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the patient name:");
		String inputName = sc.nextLine();
		try(Connection conn = DatabaseConnection.openConnection()){
			Statement stmt = conn.createStatement();
			String patientName =inputName;

			patientName = patientName.replace("'", "");
			patientName = patientName.replace("--", "");
			patientName = patientName.replace(";", "");

			String sql = "SELECT * FROM Patients WHERE full_name = ?";

			PreparedStatement ps = conn.prepareStatement(sql);
			ps.setString(1, inputName);

			ResultSet rs = ps.executeQuery();

			while (rs.next()) {
				System.out.println(rs.getString("full_name"));
			}

			while (rs.next()) {
				System.out.println(rs.getString("full_name"));
			}
		} catch(SQLException e){
			System.err.println(e.getMessage());
		}
	}
}
/**
 * PHẦN 1 - PHÂN TÍCH
 *
 * Khi nối chuỗi trực tiếp:
 * SQL = "SELECT * FROM Patients WHERE full_name = '" + patientName + "'"
 *
 * Nếu hacker nhập:
 * patientName = "' OR 1=1 --"
 *
 * Câu SQL sẽ trở thành:
 * SELECT * FROM Patients WHERE full_name = '' OR 1=1 --'
 *
 * Phân tích:
 * - '' → sai (không có tên rỗng)
 * - OR 1=1 → luôn đúng
 * - -- → comment phần còn lại
 *
 * ⇒ Điều kiện WHERE luôn TRUE
 * ⇒ Trả về toàn bộ dữ liệu bệnh nhân
 *
 * Đây là lỗi SQL Injection do nối chuỗi trực tiếp.
 */