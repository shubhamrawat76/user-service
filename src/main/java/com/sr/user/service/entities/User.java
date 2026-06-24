package com.sr.user.service.entities;

import jakarta.persistence.*;
import lombok.Data;

import java.util.List;

@Entity
@Table(name ="micro_users")
@Data
public class User {

    @Id
    @Column(name="ID")
    private  String userId;

    @Column(name="NAME")
    private String name;

    @Column(name="EMAIl")
    private  String email;

    @Column(name="ABOUT")
    private  String about;
    //other user property you want

    @Transient
    private List<Rating> rating;  //we will get this from ratingServices via request

}
