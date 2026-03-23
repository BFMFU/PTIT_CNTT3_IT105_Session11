package presentation;

import entity.Appointment;
import persistence.AppointmentRepository;

import java.sql.Date;
import java.util.List;
import java.util.Scanner;

public class MainMenu {
	public class Main {
		public static void main(String[] args) {

			AppointmentRepository repo = new AppointmentRepository();
			Scanner sc = new Scanner(System.in);

			while (true) {
				System.out.println("\n===== MENU =====");
				System.out.println("1. Thêm lịch khám");
				System.out.println("2. Xem tất cả");
				System.out.println("3. Cập nhật");
				System.out.println("4. Xóa");
				System.out.println("5. Tìm theo ID");
				System.out.println("6. Thoát");

				int choice = sc.nextInt();
				sc.nextLine();

				switch (choice) {
					case 1:
						System.out.print("Tên bệnh nhân: ");
						String name = sc.nextLine();

						System.out.print("Ngày (yyyy-mm-dd): ");
						Date date = Date.valueOf(sc.nextLine());

						System.out.print("Tên bác sĩ: ");
						String doctor = sc.nextLine();

						repo.addAppointment(new Appointment(0, name, date, doctor, "Scheduled"));
						break;

					case 2:
						List<Appointment> list = repo.getAllAppointments();
						for (Appointment a : list) {
							System.out.println(a.getId() + " - " + a.getPatientName()
									                   + " - " + a.getAppointmentDate()
									                   + " - " + a.getDoctorName()
									                   + " - " + a.getStatus());
						}
						break;

					case 3:
						System.out.print("ID: ");
						int idUpdate = sc.nextInt();
						sc.nextLine();

						System.out.print("Tên mới: ");
						String newName = sc.nextLine();

						System.out.print("Ngày mới: ");
						Date newDate = Date.valueOf(sc.nextLine());

						System.out.print("Bác sĩ mới: ");
						String newDoctor = sc.nextLine();

						repo.updateAppointment(new Appointment(idUpdate, newName, newDate, newDoctor, "Updated"));
						break;

					case 4:
						System.out.print("ID cần xóa: ");
						repo.deleteAppointment(sc.nextInt());
						break;

					case 5:
						System.out.print("ID cần tìm: ");
						Appointment a = repo.getAppointmentById(sc.nextInt());

						if (a != null)
							System.out.println(a.getPatientName() + " - " + a.getDoctorName());
						else
							System.out.println("Không tìm thấy!");
						break;

					case 6:
						return;
				}
			}
		}
	}
}