/**
 * TÀI LIỆU CHI TIẾT LUỒNG HOẠT ĐỘNG DỰ ÁN MOVIE WEB
 * Ngôn ngữ: Tiếng Việt
 * Vị trí: Default Package (src/java)
 */
public class ProjectDocumentation {

    public static void main(String[] args) {
        System.out.println("--- HƯỚNG DẪN CHI TIẾT KIẾN TRÚC VÀ LUỒNG CHẠY ---");

        /*
         * I. KIẾN TRÚC TỔNG QUAN (MVC Pattern)
         * -------------------------------------------------------------------------
         * 1. Model (Thế giới thực thể): 
         *    - Nằm trong package `model`. Định nghĩa các lớp như `Movie`, `Account`, `Order`, `Category`...
         *    - Tương ứng 1-1 với các bảng trong Database SQL Server.
         * 
         * 2. DAL/DAO (Data Access Layer):
         *    - Nằm trong package `dal` hoặc `dao`. 
         *    - `DBContext.java`: Quản lý kết nối JDBC, nạp Driver và thông tin Server.
         *    - Các lớp DAO (MovieDAO, AccountDAO...): Chứa các câu lệnh SQL (SELECT, INSERT, UPDATE, DELETE).
         * 
         * 3. Controller (Servlet):
         *    - Nằm trong package `controller`. 
         *    - Tiếp nhận Request từ trình duyệt, gọi DAO xử lý dữ liệu, sau đó đẩy sang JSP.
         * 
         * 4. View (JSP):
         *    - Nằm trong thư mục `web/`. 
         *    - Sử dụng JSTL (<c:if>, <c:forEach>) và EL (${...}) để hiển thị dữ liệu động.
         * -------------------------------------------------------------------------
         */

        /*
         * II. LUỒNG CHẠY CHI TIẾT CỦA CÁC CHỨC NĂNG CHÍNH
         * -------------------------------------------------------------------------
         * 1. LUỒNG TRANG CHỦ & PHÂN TRANG (HomeServlet.java -> /home)
         *    - User truy cập -> Servlet đọc các tham số: `page` (trang hiện tại), `search` (từ khóa), 
         *      `categoryId`, `type`, `isFree`.
         *    - Gọi `movieDao.countMovies(...)` để biết tổng số phim thỏa mãn điều kiện lọc.
         *    - Tính toán `totalPages = Math.ceil(total / pageSize)`.
         *    - Gọi `movieDao.getMoviesPaginated(...)` sử dụng `OFFSET...FETCH NEXT` trong SQL để lấy đúng 
         *      phim theo trang hiện tại (mỗi trang 20 phim).
         *    - `HomeServlet` cũng lấy `trendingMovies` (Top 10 lượt xem) gán vào slider "Phim Hot".
         * 
         * 2. LUỒNG XEM PHIM & PHƯƠNG THỨC THANH TOÁN (MovieDetailServlet.java -> /movie-detail)
         *    - Khi xem phim, hệ thống kiểm tra `session.getAttribute("account")`.
         *    - Biến `canWatch` được tính toán:
         *      + Nếu `movie.isFree() == true` -> `canWatch = true`.
         *      + Nếu `movie.isFree() == false`:
         *         * Nếu User chưa đăng nhập -> `canWatch = false`.
         *         * Nếu User là ADMIN -> `canWatch = true`.
         *         * Nếu User có `accountStatus` là VIP/SVIP và `expirationDate >= Today` -> `canWatch = true`.
         *    - Ở JSP: Nếu `canWatch` là false, thay trình phát video bằng bảng "Yêu cầu nâng cấp".
         * 
         * 3. LUỒNG THANH TOÁN VNPAY (UpgradeAccountServlet & VNPAYReturnServlet)
         *    - Bước A (Khởi tạo): `UpgradeAccountServlet` tạo `vnp_TxnRef` (mã ngẫu nhiên) và `vnp_OrderInfo` 
         *      theo định dạng `Up:{userId}:{type}:{txnRef}`. Sinh chữ ký HMAC-SHA512. Chuyển hướng sang VNPay.
         *    - Bước B (Xử lý kết quả): Sau khi trả tiền, VNPay gọi về `/vnpay-return`.
         *    - Bước C (Xác thực): Servlet kiểm tra lại Chữ ký (Secure Hash) để chống gian lận dữ liệu.
         *    - Bước D (Cập nhật): 
         *       * Nếu thành công: Gọi `accountDao.upgradeAccount` để cộng thêm tháng (6 hoặc 12) vào 
         *         `expirationDate`, đổi hạng tài khoản, lưu Order status 'PAID'.
         *       * Nếu lỗi: Lưu Order status 'FAILED' để Admin quản lý.
         * 
         * 4. LUỒNG QUẢN TRỊ (ADMIN)
         *    - `AdminDashboardServlet`: Tổng hợp dữ liệu từ nhiều bảng để hiển thị con số thống kê.
         *    - CRUD Phim: `AddMovieServlet` (Upload file ảnh lên thư mục assets), `EditMovieServlet`, `DeleteMovieServlet`.
         *    - Xử lý Xóa tài khoản: Khi xóa User, AccountDAO thực hiện **Transaction** (AutoCommit = false) 
         *      để xóa sạch liên kết trong các bản con trước (LoginHistory, Watchlist, Order, Review) 
         *      nhằm tránh lỗi khóa ngoại (Foreign Key Constraint).
         * -------------------------------------------------------------------------
         */

        /*
         * III. CẤU TRÚC DATABASE QUAN TRỌNG
         * -------------------------------------------------------------------------
         * - Account: [id, name, email, password, role, account_status, expiration_date]
         * - Movie: [id, name, image, description, isFree, views, publishedDate, ...]
         * - Episode: [id, movieId, episodeNumber, movieLink, ...]
         * - Orders: [id, accountId, packageName, amount, status, orderInfo, orderDate]
         * - LoginHistory: [id, accountId, loginTime]
         * -------------------------------------------------------------------------
         */
         
        System.out.println("Tài liệu này cung cấp cái nhìn sâu sắc về mọi ngóc ngách của mã nguồn.");
    }
}
