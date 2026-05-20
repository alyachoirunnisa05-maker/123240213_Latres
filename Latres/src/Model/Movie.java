/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Model;

/**
 *
 * @author MyBook Pro L
 */
public class Movie implements MovieInterface{

    private int id;
    private String judul;
    private double alur;
    private double penokohan;
    private double akting;
    private double rating;
    
    public Movie() {
        
    }
    
    public Movie (String judul, double alur, double penokohan, double akting)
    {
        this.judul = judul;
        this.alur = alur;
        this.penokohan = penokohan;
        this.akting = akting;
        this.rating = hitungRating();
    }

    @Override
    public double hitungRating() {
        return (alur + penokohan + akting) / 3;
    }
    
    public int getId()
    {
        return id;
    }
    
    public void setId(int id)
    {
        this.id = id;
    }
    
    public String getJudul()
    {
        return judul;
    }
    
    public void setJudul(String judul)
    {
        this.judul = judul;
    }
    
    public double getAlur()
    {
        return alur;
    }
    
    public void setAlur(double alur)
    {
        this.alur = alur;
    }
    
    public double getPenokohan()
    {
        return penokohan;
    }
    
    public void setPenokohan(double penokohan)
    {
        this.penokohan = penokohan;
    }
    
    public double getAkting()
    {
        return akting;
    }
    
    public void setAkting(double akting)
    {
        this.akting = akting;
    }
    
    public double getRating()
    {
        return rating;
    }
    
    public void setRating(double rating)
    {
        this.rating = rating;
    }
}