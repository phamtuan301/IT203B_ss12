package btvn.Ex5;

import java.util.Scanner;
import java.sql.Connection;

public class Main {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        PatientDAO dao = new PatientDAO();

        while (true) {
            System.out.println("---MENU ---");
            System.out.println("1. Danh sach benh nhan");
            System.out.println("2. Them benh nhan");
            System.out.println("3. Cap nhat benh an");
            System.out.println("4. Xuat vien & tinh phi");
            System.out.println("5. Thoat");

            int choice = Integer.parseInt(sc.nextLine());

            try (Connection conn = DBConnection.getConnection()) {

                switch (choice) {
                    case 1:
                        dao.getAll(conn);
                        break;

                    case 2:
                        Patient p = new Patient();
                        System.out.print("Code: "); p.setCode(sc.nextLine());
                        System.out.print("Ten: "); p.setName(sc.nextLine());
                        System.out.print("Tuoi: "); p.setAge(Integer.parseInt(sc.nextLine()));
                        System.out.print("Khoa: "); p.setDepartment(sc.nextLine());
                        System.out.print("Benh: "); p.setDisease(sc.nextLine());
                        System.out.print("So ngay: "); p.setDaysAdmitted(Integer.parseInt(sc.nextLine()));

                        dao.insert(conn, p);
                        break;

                    case 3:
                        System.out.print("ID: ");
                        int id = Integer.parseInt(sc.nextLine());
                        System.out.print("Benh moi: ");
                        String disease = sc.nextLine();

                        dao.updateDisease(conn, id, disease);
                        break;

                    case 4:
                        System.out.print("ID: ");
                        int pid = Integer.parseInt(sc.nextLine());
                        System.out.print("So ngay nam vien: ");
                        int days = Integer.parseInt(sc.nextLine());

                        dao.discharge(conn, pid, days);
                        break;

                    case 5:
                        return;
                }
            }
        }
    }
}
