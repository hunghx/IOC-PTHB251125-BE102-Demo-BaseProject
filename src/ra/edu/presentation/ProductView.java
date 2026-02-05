package ra.edu.presentation;

import ra.edu.bussiness.IProductService;
import ra.edu.bussiness.impl.ProductServiceImpl;
import ra.edu.model.Product;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class ProductView {
    private static final IProductService productService = new ProductServiceImpl();

    public static void showMenu(Scanner sc) {
        while (true) {
            System.out.println("""
                        -----------------MENU PRODUCT--------------
                        1. Hiển thị danh sách dưới dạng bảng
                        2. Thêm mới
                        3. Cập nhật
                        4. Xóa
                        5. Thống kê số lượng theo khoảng gia
                        0. Thoát
                        -------------------------------------------
                    """);
            System.out.println("Nhập lựa chọn : ");
            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1:
                    showListProduct();
                    break;
                case 2:
                    addProduct(sc);
                    break;
                case 3:
                    updateStudent(sc);
                    break;
                case 4:
                    deleteProduct(sc);
                    break;
                case 5:
                    statistProduct();
                    break;
                case 0:
                    return;
                default:
                    System.out.println("Lựa chọn ko hợp le !!");
            }
        }
    }

    // Thống kê
    private static void statistProduct(){
        Map<String, Integer> map = productService.statisticsProduct();
        if (map.isEmpty()){
            System.out.println("ko có sp nào");
        }else{
            for (Map.Entry<String, Integer> entry : map.entrySet()) {
                System.out.printf("Loại : %s - Số lượng : %d\n", entry.getKey(), entry.getValue());
            }
        }
    }
    // Xóa
    private static void deleteProduct(Scanner sc) {
        System.out.println("Chọn SP cần xóa theo id : ");
        String id = sc.nextLine();

        if(productService.existById(id)){
            productService.delete(id);
            System.out.println("Xóa thành công");
        }else {
            System.out.println("Không tìm thấy sp");
        }
    }

    // cập nhật
    private static void updateStudent(Scanner sc) {
        //
        System.out.println("Chọn SP cần cập nhật theo id : ");
        String id = sc.nextLine();

        Product product = productService.findById(id);
        if (product == null) {
            System.out.println("ko có sp phù hợp !!");
            return;
        }
        // hiển th thông tin cũ
        System.out.printf("+%s+%s+%s+%s+%s+%s+\n", "-".repeat(7), "-".repeat(17), "-".repeat(14), "-".repeat(10), "-".repeat(22), "-".repeat(22));
        System.out.printf("| %-5s | %-15s | %-10s $ | %-8s | %-20s | %-20s |\n", "ID", "Name", "Price", "Quantity", "CreateAt", "UpdateAt");
        product.displayData();
        System.out.printf("+%s+%s+%s+%s+%s+%s+\n", "-".repeat(7), "-".repeat(17), "-".repeat(14), "-".repeat(10), "-".repeat(22), "-".repeat(22));

        // Cập nhật thông tin mới
        System.out.println("-------Cập nhật thông tin-------");
        System.out.println("1. Cập nhật tên");
        System.out.println("2. Cập nhật giá");
        System.out.println("3. Cập nhật số lương");

        System.out.println("CHọn chức năng : ");
        int choice = Integer.parseInt(sc.nextLine());
        switch (choice) {
            case 1:
                product.setName(sc.nextLine());
                break;
            case 2:
                product.setPrice(Double.parseDouble(sc.nextLine()));
                break;
            case 3:
                product.setQuantity(Integer.parseInt(sc.nextLine()));
                break;
        }
        product.setUpdateAt(LocalDateTime.now());

        productService.update(product,id);
        System.out.println("Cập nhật thành công");
    }

    // thêm mơus
    private static void addProduct(Scanner sc) {
        Product p = new Product();
        p.inputData(sc);

        while (productService.existById(p.getId())) {
            System.out.println("ID đã tồn tại, vui lòng nhập lại!!");
            p.setId(sc.nextLine());
        }


        // lưu vào service
        productService.add(p);
        System.out.println("Thêm mới s phẩm thành công !!!");
    }

    // hển thị
    private static void showListProduct() {
        List<Product> products = productService.findAll();
        if (products.isEmpty()) {
            System.out.println("Danh sách sản phẩm trống !!!");
        } else {
            System.out.printf("+%s+%s+%s+%s+%s+%s+\n", "-".repeat(7), "-".repeat(17), "-".repeat(14), "-".repeat(10), "-".repeat(22), "-".repeat(22));
            System.out.printf("| %-5s | %-15s | %-10s $ | %-8s | %-20s | %-20s |\n", "ID", "Name", "Price", "Quantity", "CreateAt", "UpdateAt");
            System.out.printf("+%s+%s+%s+%s+%s+%s+\n", "-".repeat(7), "-".repeat(17), "-".repeat(14), "-".repeat(10), "-".repeat(22), "-".repeat(22));
            for (Product p : products) {
                p.displayData();
                System.out.printf("+%s+%s+%s+%s+%s+%s+\n", "-".repeat(7), "-".repeat(17), "-".repeat(14), "-".repeat(10), "-".repeat(22), "-".repeat(22));
            }
        }
    }
}
