/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.util.Date;

/**
 * Lớp đại diện cho một bộ phim trong hệ thống
 */
public class Movie {
    private int id;             // ID duy nhất của bộ phim
    private String name;        // Tên phim (Tiếng Việt hoặc Tiếng Anh)
    private String image;       // Đường dẫn ảnh poster phim
    private String description; // Nội dung tóm tắt phim
    private Date publishedDate; // Ngày phát hành/đăng tải
    private boolean isFree;     // Phim miễn phí hay trả phí
    private int categoryId;     // ID thể loại liên kết
    private String movieLink;   // Đường dẫn xem phim chính (nếu không có tập)
    private int type;           // Loại phim (1: Phim lẻ, 2: Phim bộ)
    private String trailerLink; // Đường dẫn video trailer
    private String status;      // Trạng thái/Chất lượng (VD: HD, Vietsub, Full)
    private String director;    // Đạo diễn
    private String duration;    // Thời lượng (VD: 90 phút, 12 tập)
    private String language;    // Ngôn ngữ/Phụ đề
    private String origin;      // Quốc gia sản xuất
    private String actors;      // Danh sách diễn viên
    private int views;          // Tổng số lượt xem

    /**
     * Khởi tạo mặc định
     */
    public Movie() {
    }

    /**
     * Khởi tạo đầy đủ các thuộc tính của phim
     */
    public Movie(int id, String name, String image,
            String description, Date publishedDate,
            boolean isFree, int categoryId, String movieLink, int type, String trailerLink,
            String status, String director, String duration, String language, String origin, String actors, int views) {
        this.id = id;
        this.name = name;
        this.image = image;
        this.description = description;
        this.publishedDate = publishedDate;
        this.isFree = isFree;
        this.categoryId = categoryId;
        this.movieLink = movieLink;
        this.type = type;
        this.trailerLink = trailerLink;
        this.status = status;
        this.director = director;
        this.duration = duration;
        this.language = language;
        this.origin = origin;
        this.actors = actors;
        this.views = views;
    }

    // Các phương thức Getter và Setter

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Date getPublishedDate() {
        return publishedDate;
    }

    public void setPublishedDate(Date publishedDate) {
        this.publishedDate = publishedDate;
    }

    public boolean isFree() {
        return isFree;
    }

    public void setFree(boolean isFree) {
        this.isFree = isFree;
    }

    public int getCategoryId() {
        return categoryId;
    }

    public void setCategoryId(int categoryId) {
        this.categoryId = categoryId;
    }

    public String getMovieLink() {
        return movieLink;
    }

    public void setMovieLink(String movieLink) {
        this.movieLink = movieLink;
    }

    public int getType() {
        return type;
    }

    public void setType(int type) {
        this.type = type;
    }

    public String getTrailerLink() {
        return trailerLink;
    }

    public void setTrailerLink(String trailerLink) {
        this.trailerLink = trailerLink;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getDirector() {
        return director;
    }

    public void setDirector(String director) {
        this.director = director;
    }

    public String getDuration() {
        return duration;
    }

    public void setDuration(String duration) {
        this.duration = duration;
    }

    public String getLanguage() {
        return language;
    }

    public void setLanguage(String language) {
        this.language = language;
    }

    public String getOrigin() {
        return origin;
    }

    public void setOrigin(String origin) {
        this.origin = origin;
    }

    public String getActors() {
        return actors;
    }

    public void setActors(String actors) {
        this.actors = actors;
    }

    public int getViews() {
        return views;
    }

    public void setViews(int views) {
        this.views = views;
    }
}
