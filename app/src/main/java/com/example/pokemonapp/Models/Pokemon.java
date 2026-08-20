package com.example.pokemonapp.Models;

public class Pokemon {
    private int id;
    private String name;
    private String imageUrl;
    public Pokemon(int id, String name, String imageUrl) { //Constructor
        this.id = id;
        this.name = name;
        this.imageUrl = imageUrl;
    }
    public int getId(){
        return id;
    }
    public void setId (int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getImageUrl(){
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

}
