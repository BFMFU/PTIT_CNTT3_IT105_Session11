package presentation;

import entity.Doctor;
import persistence.DoctorRepository;

import java.util.List;
import java.util.Scanner;

public class Main {
	public static void main(String[] args) {

		DoctorRepository repo = new DoctorRepository();
		Scanner sc = new Scanner(System.in);

		while (true) {
			System.out.println("\n===== MENU =====");
			System.out.println("1. Xem danh sách bác sĩ");
			System.out.println("2. Thêm bác sĩ");
			System.out.println("3. Thống kê chuyên khoa");
			System.out.println("4. Thoát");

			int choice = sc.nextInt();
			sc.nextLine();

			switch (choice) {
				case 1:
					List<Doctor> list = repo.getAll();
					for (Doctor d : list) {
						System.out.println(d.getId() + " - " + d.getName() + " - " + d.getSpecialty());
					}
					break;

				case 2:
					System.out.print("ID: ");
					int id = sc.nextInt();
					sc.nextLine();

					System.out.print("Tên: ");
					String name = sc.nextLine();

					System.out.print("Chuyên khoa: ");
					String sp = sc.nextLine();

					repo.insert(new Doctor(id, name, sp));
					break;

				case 3:
					repo.countBySpecialty();
					break;

				case 4:
					System.out.println("Thoát...");
					return;
			}
		}
	}
}