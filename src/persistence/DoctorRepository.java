package persistence;


import entity.Doctor;
import utils.DatabaseConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DoctorRepository {

	public List<Doctor> getAll() {
		List<Doctor> list = new ArrayList<>();

		String sql = "SELECT * FROM Doctors";

		try (
				Connection conn = DatabaseConnection.openConnection();
				PreparedStatement ps = conn.prepareStatement(sql);
				ResultSet rs = ps.executeQuery();
		) {
			while (rs.next()) {
				list.add(new Doctor(
						rs.getInt("id"),
						rs.getString("name"),
						rs.getString("specialty")
				));
			}
		} catch (Exception e) {
			System.out.println("Lỗi lấy danh sách: " + e.getMessage());
		}
		return list;
	}

	public boolean insert(Doctor d) {
		String sql = "INSERT INTO Doctors(id, name, specialty) VALUES (?, ?, ?)";

		try (
				Connection conn = DatabaseConnection.openConnection();
				PreparedStatement ps = conn.prepareStatement(sql);
		) {
			ps.setInt(1, d.getId());
			ps.setString(2, d.getName());
			ps.setString(3, d.getSpecialty());

			return ps.executeUpdate() > 0;

		} catch (SQLIntegrityConstraintViolationException e) {
			System.out.println("Trùng mã bác sĩ!");
		} catch (Exception e) {
			System.out.println("Lỗi thêm: " + e.getMessage());
		}
		return false;
	}

	public void countBySpecialty() {
		String sql = "SELECT specialty, COUNT(*) as total FROM Doctors GROUP BY specialty";

		try (
				Connection conn = DatabaseConnection.openConnection();
				PreparedStatement ps = conn.prepareStatement(sql);
				ResultSet rs = ps.executeQuery();
		) {
			while (rs.next()) {
				System.out.println(
						rs.getString("specialty") + " : " + rs.getInt("total")
				);
			}
		} catch (Exception e) {
			System.out.println("Lỗi thống kê: " + e.getMessage());
		}
	}
}
