package ra.edu.presentation;

import java.util.Scanner;

public class MainApplication {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        run(input);
    }

    public static void run(Scanner input) {
        while (true) {
            System.out.println("--------------------MAIN MENU------------------");
            System.out.println("1. Quản lý sinh viên");
            System.out.println("2. Quản lý sản phẩm");
            System.out.println("0. Thoát");
            System.out.println("Nhập lựa chọn");
            int choice = Integer.parseInt(input.nextLine());

            switch (choice) {
                case 1:
                    StudentView.showMenu(input);
                    break;
                case 2:
                    ProductView.showMenu(input);
                    break;
                case 0:
                    return;
                default:
                    System.out.println("Lựa chọn ko hợp lệ");
            }

        }


    }
}
