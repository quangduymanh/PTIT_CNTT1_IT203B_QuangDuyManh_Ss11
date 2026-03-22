package Bai05.presentation;
import Bai05.business.DoctorService;
import Bai05.model.Doctor;
import java.util.Scanner;
//các kịch bản lỗi:
//1. Nhập trùng doctor_id (Primary Key)
//- Bị lỗi SQLIntegrityConstraintViolationException
//2. Nhập specialty quá dài
//- Lỗi vượt quá VARCHAR
//3. Nhập sai kiểu dữ liệu (vd: nhập chữ vào ID)
//- InputMismatchException
//4. Mất kết nối DB
//- SQLException
//- xử lý bằng try-catch và thông báo lỗi.
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        DoctorService service = new DoctorService();
        while (true) {
            System.out.println("\nMENU");
            System.out.println("1. Xem danh sách bác sĩ");
            System.out.println("2. Thêm bác sĩ");
            System.out.println("3. Thống kê chuyên khoa");
            System.out.println("4. Thoát");
            System.out.print("Chọn: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    service.showDoctors();
                    break;
                case 2:
                    try {
                        System.out.print("ID: ");
                        int id = sc.nextInt(); sc.nextLine();
                        System.out.print("Tên:");
                        String name = sc.nextLine();
                        System.out.print("Chuyên khoa:");
                        String spec = sc.nextLine();

                        service.addDoctor(new Doctor(id, name, spec));
                    } catch (Exception e) {
                        System.out.println("Lỗi nhập dữ liệu");
                    }
                    break;
                case 3:
                    service.statistic();
                    break;
                case 4:
                    System.out.println("Thoát");
                    return;
                default:
                    System.out.println("Sai lựa chọn");
            }
        }
    }
}