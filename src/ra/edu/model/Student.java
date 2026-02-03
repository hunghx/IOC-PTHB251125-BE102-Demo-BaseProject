package ra.edu.model;

import java.util.Scanner;

public class Student implements IBaseModel{
    private String id;
    private String name;
    private String email;
    private String phone;

    public Student() {

    }

    public Student(String id, String name, String email, String phone) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.phone = phone;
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

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    // phương thức nhập và xuất dữ liệu

    @Override
    public void inputData(Scanner sc) {

    }

    @Override
    public void displayData() {
        System.out.printf("ID : %s | Name: %s | Email: %s | Phone : %s  \n",id,name,email,phone);
    }
}
