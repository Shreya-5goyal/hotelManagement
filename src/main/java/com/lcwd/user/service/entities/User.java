package com.lcwd.user.service.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Transient;
import lombok.Getter;
import lombok.Setter;

import java.util.List;


@Getter
@Setter

@Entity
@Table(name="micro_users")
public class User {
    @Id
    @Column(name="ID")
    private String  userId;
    @Column(name="NAME",length=20)
    private String  name;
    @Column(name="EMAIL")
    private String email;
    @Column(name="ABOUT")
    private String  about;
    @Transient
     private List<Rating> ratings;
    public User() {
    }

    @Override
    public String toString() {
        return "User{" +
                "about='" + about + '\'' +
                ", userId='" + userId + '\'' +
                ", name='" + name + '\'' +
                ", email='" + email + '\'' +
                ", ratings=" + ratings +
                '}';
    }

    public User(String about, String email, String name, List<Rating> ratings, String userId) {
        this.about = about;
        this.email = email;
        this.name = name;
        this.ratings = ratings;
        this.userId = userId;
    }

    public List<Rating> getRatings() {
        return ratings;
    }

    public void setRatings(List<Rating> ratings) {
        this.ratings = ratings;
    }


    public String getAbout() {
        return about;
    }

    public void setAbout(String about) {
        this.about = about;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }


}
