package model;

import java.util.Date;

/**
 * Lớp đại diện cho đánh giá và nhận xét phim của người dùng
 */
public class Review {
    private int id;              // ID duy nhất của đánh giá
    private int movieId;         // ID bộ phim được đánh giá
    private int accountId;       // ID tài khoản của người đánh giá
    private String accountName;  // Tên người dùng hiển thị
    private int rating;          // Số sao đánh giá (VD: 1-5 sao)
    private String comment;      // Nội dung nhận xét
    private Date createdAt;      // Thời điểm tạo đánh giá

    public Review() {
    }

    /**
     * Khởi tạo đầy đủ thông tin đánh giá
     */
    public Review(int id, int movieId, int accountId, String accountName, int rating, String comment, Date createdAt) {
        this.id = id;
        this.movieId = movieId;
        this.accountId = accountId;
        this.accountName = accountName;
        this.rating = rating;
        this.comment = comment;
        this.createdAt = createdAt;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getMovieId() {
        return movieId;
    }

    public void setMovieId(int movieId) {
        this.movieId = movieId;
    }

    public int getAccountId() {
        return accountId;
    }

    public void setAccountId(int accountId) {
        this.accountId = accountId;
    }

    public String getAccountName() {
        return accountName;
    }

    public void setAccountName(String accountName) {
        this.accountName = accountName;
    }

    public int getRating() {
        return rating;
    }

    public void setRating(int rating) {
        this.rating = rating;
    }

    public String getComment() {
        return comment;
    }

    public void setComment(String comment) {
        this.comment = comment;
    }

    public Date getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Date createdAt) {
        this.createdAt = createdAt;
    }
}
