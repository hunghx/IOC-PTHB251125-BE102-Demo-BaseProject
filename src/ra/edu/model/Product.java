package ra.edu.model;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Scanner;

public class Product {
    private String id;
    private String name;
    private double price;
    private int quantity;
    private LocalDateTime createAt;
    private LocalDateTime updateAt;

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
}
