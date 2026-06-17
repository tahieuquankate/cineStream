package model;
import java.util.Date;

public class Comment {
    private int    id;
    private int    idUser;
    private int    idMovie;
    private String content;
    private Date   createDate;

    public Comment() {}
    public Comment(int id, int idUser, int idMovie, String content, Date createDate) {
        this.id = id; this.idUser = idUser; this.idMovie = idMovie;
        this.content = content; this.createDate = createDate;
    }

    public int    getId()              { return id; }
    public void   setId(int id)        { this.id = id; }
    public int    getIdUser()          { return idUser; }
    public void   setIdUser(int v)     { this.idUser = v; }
    public int    getIdMovie()         { return idMovie; }
    public void   setIdMovie(int v)    { this.idMovie = v; }
    public String getContent()         { return content; }
    public void   setContent(String c) { this.content = c; }
    public Date   getCreateDate()      { return createDate; }
    public void   setCreateDate(Date d){ this.createDate = d; }

    @Override public String toString() {
        return "Comment{idUser=" + idUser + ", content='" + content + "'}";
    }
}
