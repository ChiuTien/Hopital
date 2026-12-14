package model;

public class Genre {
    private int genre_id;
    private String genre_val;

    public Genre() {
    }

    public Genre(int id, String val) {
        this.genre_id = id;
        this.genre_val = val;
    }

    public int getGenre_id() {
        return genre_id;
    }

    public void setGenre_id(int genre_id) {
        this.genre_id = genre_id;
    }

    public String getGenre_val() {
        return genre_val;
    }

    public void setGenre_val(String genre_val) {
        this.genre_val = genre_val;
    }

}
