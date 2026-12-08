/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;


/**
 * Lớp đại diện cho tài khoản người dùng trong hệ thống
 */
public class Account {

    private int id;           // ID duy nhất của tài khoản
    private String name;      // Tên hiển thị người dùng
    private String email;     // Email đăng nhập
    private String password;  // Mật khẩu (đã mã hóa hoặc plain text tùy hệ thống)
    private String role;      // Vai trò (Admin/User)
    private String accountStatus; // Trạng thái (Free, VIP, SVIP)
    private java.sql.Date expirationDate; // Ngày hết hạn

    /**
     * Khởi tạo mặc định
     */
    public Account() {
    }

    /**
     * Khởi tạo đầy đủ tham số cơ bản
     */
    public Account(int id, String name, String email, String password, String role) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.password = password;
        this.role = role;
    }

    /**
     * Khởi tạo tham số bao gồm trạng thái và ngày hết hạn
     */
    public Account(int id, String name, String email, String password, String role, String accountStatus, java.sql.Date expirationDate) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.password = password;
        this.role = role;
        this.accountStatus = accountStatus;
        this.expirationDate = expirationDate;
    }

    // Các phương thức Getter và Setter với chú thích tiếng Việt
    
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }

    public String getAccountStatus() { return accountStatus; }
    public void setAccountStatus(String accountStatus) { this.accountStatus = accountStatus; }

    public java.sql.Date getExpirationDate() { return expirationDate; }
    public void setExpirationDate(java.sql.Date expirationDate) { this.expirationDate = expirationDate; }
}
