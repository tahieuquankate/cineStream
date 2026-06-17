package model;

public class User {
    protected int    id;
    protected String email;
    protected String password;

    public User() {}
    public User(int id, String email, String password) {
        this.id = id; this.email = email; this.password = password;
    }

    public void login(String email, String password)    { System.out.println("Login: " + email); }
    public void register(String email, String password) { System.out.println("Register: " + email); }
    public void searchMovie(Movie movie)                { System.out.println("Search: " + movie.getNameMovie()); }

    public int    getId()                  { return id; }
    public void   setId(int id)            { this.id = id; }
    public String getEmail()               { return email; }
    public void   setEmail(String email)   { this.email = email; }
    public String getPassword()            { return password; }
    public void   setPassword(String p)    { this.password = p; }

    @Override public String toString() { return "User{id=" + id + ", email='" + email + "'}"; }
}
