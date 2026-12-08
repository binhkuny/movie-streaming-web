package model;

/**
 * Lớp đại diện cho thể loại phim (Ví dụ: Hành động, Tình cảm, ...)
 */
public class Category {
    private int id;      // ID thể loại
    private String name; // Tên thể loại

    public Category() {
    }

    public Category(int id, String name) {
        this.id = id;
        this.name = name;
    }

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
}
