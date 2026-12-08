    /*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dal;
import java.sql.Connection;
import java.sql.DriverManager;

/**
 *
 * @author An_Dx
 */
/**
 * Lớp cấu hình kết nối Cơ sở dữ liệu SQL Server
 */
public class DBContext {
     // Chuỗi kết nối đến SQL Server
     private static final String URL =
            "jdbc:sqlserver://localhost:1433;databaseName=MovieManagementtest;encrypt=true;trustServerCertificate=true";

    private static final String USER = "sa";      // Tài khoản SQL
    private static final String PASSWORD = "sa"; // Mật khẩu SQL

    /**
     * Thiết lập và trả về kết nối đến CSDL
     * @return Kết nối Connection hoặc null nếu có lỗi
     */
      public static Connection getConnection() {
        try {
            // Tải driver SQL Server
            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
            // Trả về đối tượng Connection
            return DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }
}
