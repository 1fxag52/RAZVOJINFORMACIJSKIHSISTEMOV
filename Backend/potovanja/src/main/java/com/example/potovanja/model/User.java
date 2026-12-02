package com.example.potovanja.model;

import jakarta.persistence.*;

@Entity 
@Table(name="user1")
public class User {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Integer id;
    @Column(unique=true, nullable=false)
    private String username;

    @Column(nullable=false)
    private String password;

    @Column(nullable=false)
    private boolean isAdmin;

    public User(){}
    public User(String username, String password, boolean isAdmin){
        this.username=username;
        this.password=password;
        this.isAdmin=isAdmin;
    }

    public Integer getId(){
        return id;
    }

    public void setId(Integer id){
        this.id=id;
    }

    public String getUsername(){
        return username;
    }

    public void setUsername(String username){
        this.username=username;
    }

    public String getPassword(){
        return password;
    }

    public void setPassword(String password){
        this.password=password;
    }

    public boolean getIsAdmin(){
    return isAdmin;
    }

    public void setIsAdmin(boolean isAdmin){
        this.isAdmin=isAdmin;
    }




    
}
