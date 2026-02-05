package ra.edu.presentation;

import ra.edu.bussiness.IStudentService;
import ra.edu.bussiness.impl.StudentServiceImpl;
import ra.edu.model.Student;

import java.util.List;
import java.util.Scanner;

public class StudentView {
    private static final IStudentService studentService = new StudentServiceImpl();

    public static void showMenu(Scanner scanner) {
        while (true) {
            System.out.println("-------------------STUDENT MENU------------------------");
            System.out.println("1. Hiển thị danh sách sinh vien ");
            System.out.println("2. Thêm mới sinh viên");
            System.out.println("3. Cập nhật thông tin sinh viên");
            System.out.println("4. Xóa sinh viên");
            System.out.println("5. Tim kiếm sinh viên theo viên");
            System.out.println("6. Sắp xếp sinh viên theo tên a - z");
            System.out.println("7. Thoát");
            System.out.println("Nhap lua chon : ");
            int choice = Integer.parseInt(scanner.nextLine());

            switch (choice) {
                case 1:
                    showListStudent();
                    break;
                case 6:
                    sortListStudent();
                    break;
                case 7:
                    return;
            }
        }
    }

    private static void showListStudent() {
        List<Student> list = studentService.findAll();
        if (list.isEmpty()) {
            System.out.println("Danh sách trống");
        } else {
            for (Student student : list) {
                student.displayData();
            }
        }
    }

    private static void sortListStudent() {
        studentService.sort();
        System.out.println("---Danh sách sau khi sắp xếp là : ");
        showListStudent();
    }
}
