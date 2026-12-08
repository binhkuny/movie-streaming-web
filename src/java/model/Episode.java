package model;

/**
 * Lớp đại diện cho một tập phim cụ thể
 */
public class Episode {
    private int id;             // ID duy nhất của tập phim
    private int movieId;        // ID của bộ phim mà tập này thuộc về
    private int episodeNumber;  // Số thứ tự tập phim (Tập 1, 2, ...)
    private String name;        // Tên tập phim
    private String videoLink;   // Đường dẫn video của tập phim

    public Episode() {
    }

    public Episode(int id, int movieId, int episodeNumber, String name, String videoLink) {
        this.id = id;
        this.movieId = movieId;
        this.episodeNumber = episodeNumber;
        this.name = name;
        this.videoLink = videoLink;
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

    public int getEpisodeNumber() {
        return episodeNumber;
    }

    public void setEpisodeNumber(int episodeNumber) {
        this.episodeNumber = episodeNumber;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getVideoLink() {
        return videoLink;
    }

    public void setVideoLink(String videoLink) {
        this.videoLink = videoLink;
    }
}
