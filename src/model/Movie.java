package model;

import java.util.ArrayList;
import java.util.List;

public class Movie implements Subject {

    private int id;
    private String nameMovie;
    private String director;
    private String actor;
    private Category category;
    private String country;
    private String link;
    private boolean isVip;

    // Observer list
    private List<Observer> observers = new ArrayList<>();

    public Movie() {}

    public Movie(int id, String nameMovie, String director, String actor,
                 Category category, String country, String link, boolean isVip) {
        this.id        = id;
        this.nameMovie = nameMovie;
        this.director  = director;
        this.actor     = actor;
        this.category  = category;
        this.country   = country;
        this.link      = link;
        this.isVip     = isVip;
    }

    // ── Subject implementation ──
    @Override
    public void register(Observer o)   { if (!observers.contains(o)) observers.add(o); }
    @Override
    public void unRegister(Observer o) { observers.remove(o); }
    @Override
    public void notifyObservers() {
        String msg = "New update on movie: " + nameMovie;
        for (Observer o : observers) o.update(msg);
    }

    // ── Business methods ──
    public void getDetails() {
        System.out.println("=== Movie: " + nameMovie + " ===");
        System.out.println("Director: " + director + " | Actor: " + actor);
        System.out.println("Country: " + country + " | VIP: " + isVip);
    }

    public void watchMovie() {
        System.out.println("Watching: " + nameMovie + " at " + link);
        notifyObservers();
    }

    // ── Getters / Setters ──
    public int      getId()           { return id; }
    public void     setId(int id)     { this.id = id; }
    public String   getNameMovie()    { return nameMovie; }
    public void     setNameMovie(String n) { this.nameMovie = n; }
    public String   getDirector()     { return director; }
    public void     setDirector(String d) { this.director = d; }
    public String   getActor()        { return actor; }
    public void     setActor(String a){ this.actor = a; }
    public Category getCategory()     { return category; }
    public void     setCategory(Category c){ this.category = c; }
    public String   getCountry()      { return country; }
    public void     setCountry(String c){ this.country = c; }
    public String   getLink()         { return link; }
    public void     setLink(String l) { this.link = l; }
    public boolean  isVip()           { return isVip; }
    public void     setVip(boolean v) { this.isVip = v; }

    @Override
    public String toString() {
        return "Movie{id=" + id + ", name='" + nameMovie + "', vip=" + isVip + "}";
    }
}
