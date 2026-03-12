package com.klef.fsad.exam;

import javax.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "restaurant")
public class Restaurant {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "restaurant_id")
    private int id;

    @Column(name = "restaurant_name", nullable = false, length = 100)
    private String name;

    @Column(name = "establishment_date")
    private LocalDate date;

    @Column(name = "status", nullable = false, length = 50)
    private String status;

    @Column(name = "location", length = 200)
    private String location;

    @Column(name = "cuisine", length = 100)
    private String cuisine;

    @Column(name = "rating")
    private double rating;

    public Restaurant() {}

    public Restaurant(String name, LocalDate date, String status,
                      String location, String cuisine, double rating) {
        this.name = name;
        this.date = date;
        this.status = status;
        this.location = location;
        this.cuisine = cuisine;
        this.rating = rating;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }

    public String getCuisine() { return cuisine; }
    public void setCuisine(String cuisine) { this.cuisine = cuisine; }

    public double getRating() { return rating; }
    public void setRating(double rating) { this.rating = rating; }

    @Override
    public String toString() {
        return "Restaurant { ID=" + id + ", Name='" + name + "', Date=" + date +
               ", Status='" + status + "', Location='" + location +
               "', Cuisine='" + cuisine + "', Rating=" + rating + " }";
    }
}
