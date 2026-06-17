package model;

public class Rating {
    private int stars;
    private int idUser;
    private int idMovie;

    public Rating() {}
    public Rating(int stars, int idUser, int idMovie) {
        this.stars = stars; this.idUser = idUser; this.idMovie = idMovie;
    }

    public int  getStars()        { return stars; }
    public void setStars(int s)   { this.stars = s; }
    public int  getIdUser()       { return idUser; }
    public void setIdUser(int v)  { this.idUser = v; }
    public int  getIdMovie()      { return idMovie; }
    public void setIdMovie(int v) { this.idMovie = v; }

    @Override public String toString() {
        return "Rating{stars=" + stars + ", idUser=" + idUser + "}";
    }
}
