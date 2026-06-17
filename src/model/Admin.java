package model;

public class Admin extends User {

    public Admin() {}
    public Admin(int id, String email, String password) {
        super(id, email, password);
    }

    public void addMovie(Movie movie)   { System.out.println("Admin added: "   + movie.getNameMovie()); }
    public void deleteMovie(Movie movie){ System.out.println("Admin deleted: " + movie.getNameMovie()); }
    public void lockAccount(User user)  { System.out.println("Locked: "        + user.getEmail()); }
    public void manager()               { System.out.println("Managing system..."); }

    @Override
    public String toString() { return "Admin{email='" + email + "'}"; }
}
