package model;

import java.sql.Timestamp;

/**
 * Lớp đại diện cho lịch sử đăng nhập của người dùng
 */
public class LoginHistory {
    private int id;              // ID bản ghi lịch sử
    private int accountId;       // ID tài khoản đăng nhập
    private String accountName;  // Tên tài khoản (để hiển thị)
    private String accountEmail; // Email tài khoản
    private String accountRole;  // Vai trò của tài khoản
    private Timestamp loginTime; // Thời điểm đăng nhập

    public LoginHistory() {}

    public LoginHistory(int id, int accountId, String accountName, String accountEmail,
                        String accountRole, Timestamp loginTime) {
        this.id = id;
        this.accountId = accountId;
        this.accountName = accountName;
        this.accountEmail = accountEmail;
        this.accountRole = accountRole;
        this.loginTime = loginTime;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getAccountId() { return accountId; }
    public void setAccountId(int accountId) { this.accountId = accountId; }

    public String getAccountName() { return accountName; }
    public void setAccountName(String accountName) { this.accountName = accountName; }

    public String getAccountEmail() { return accountEmail; }
    public void setAccountEmail(String accountEmail) { this.accountEmail = accountEmail; }

    public String getAccountRole() { return accountRole; }
    public void setAccountRole(String accountRole) { this.accountRole = accountRole; }

    public Timestamp getLoginTime() { return loginTime; }
    public void setLoginTime(Timestamp loginTime) { this.loginTime = loginTime; }
}
