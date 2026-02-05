package ra.edu.model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class Product implements IBaseModel{
    private String id;
    private String name;
    private double price;
    private int quantity;
    private LocalDateTime createAt;
    private LocalDateTime updateAt;

    public Product(String id, String name, double price, int quantity, LocalDateTime createAt, LocalDateTime updateAt) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.quantity = quantity;
        this.createAt = createAt;
        this.updateAt = updateAt;
    }
/*
    Menu chức năng :
    1. Hiển thị danh sách dưới dạng bảng
    2. Thêm mới
    3. Cập nhật
    4. Xóa
    5. Thống kê số lượng theo khoảng gia
        0 - 500000 : Hảng giá rẻ
        500000- 5000000 : Hàng rep 1:1
        > 5000000 : Hàu auth

        | Loại sp    | Số lượng |
        |Hàng giá re |  5       |
        |Hàng rep 1:1|  10      |
        |Hàng auth   |  100     |
     */

    @Override
    public void inputData(Scanner sc) {
        System.out.println("Enter Product ID");
        id = sc.nextLine();
        System.out.println("Enter Product Name");
        name = sc.nextLine();
        System.out.println("Enter Product Price");
        price = Double.parseDouble(sc.nextLine());
        System.out.println("Enter Product Quantity");
        quantity = Integer.parseInt(sc.nextLine());
        createAt = LocalDateTime.now();
    }

    @Override
    public void displayData() {
        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
        System.out.printf("| %-5s | %-15s | %-10.2f $ | %-8d | %-20s | %-20s |\n", id, name, price, quantity, createAt==null?"":createAt.format(dtf), updateAt==null?"":updateAt.format(dtf));
    }

    public Product() {
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public LocalDateTime getCreateAt() {
        return createAt;
    }

    public void setCreateAt(LocalDateTime createAt) {
        this.createAt = createAt;
    }

    public LocalDateTime getUpdateAt() {
        return updateAt;
    }

    public void setUpdateAt(LocalDateTime updateAt) {
        this.updateAt = updateAt;
    }
}
