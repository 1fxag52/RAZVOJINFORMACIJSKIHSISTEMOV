package com.example.potovanja.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
public class Trip {
    @Id 
    @GeneratedValue (strategy=GenerationType.IDENTITY)
    private int id;
    private String lokacija;
    private LocalDate start;
    private LocalDate konec;
    private String opis;

    public Trip(){}

    public int getId(){
        return id;
    }

    public void setId(int id){
        this.id=id;
    }

    public String getLokacija(){
        return lokacija;
    }

    public void setLokacija(String lokacija){
        this.lokacija=lokacija;
    }

    public LocalDate getStart(){
        return start;
    }

    public void setStart(LocalDate start){
        this.start=start;
    }

    public LocalDate getKonec(){
       return konec;
    }

    public void setKonec(LocalDate konec){
        this.konec=konec;
    }

    public String getOpis(){
        return opis;
    }

    public void setOpis(String opis){
        this.opis=opis;
    }
}
