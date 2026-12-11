package com.pokemon_backend.infraestructura;
public class Pokemon {

    int id;
    String name;
    String type;
    int baseExperience;
    int order;
    int weight;

    public Pokemon(int id, String name, String type, int baseExperience, int order, int weight) {
        this.id = id;
        this.name = name;
        this.type = type;
        this.baseExperience = baseExperience;
        this.order = order;
        this.weight = weight;
    }


    // getters
    public int getId() {return id;}
    public String getName() {return name;}
    public String getType() {return type;}
    public int getBaseExperience() {return baseExperience;}
    public int getOrder() {return order;}
    public int getWeight() {return weight;}


    // setters
    public void setId(int id) {this.id = id;}
    public void setName(String name) {this.name = name;}
    public void setType(String type) {this.type = type;}
    public void setBaseExperience(int baseExperience) {this.baseExperience = baseExperience;}
    public void setOrder(int order) {this.order = order;}
    public void setWeight(int weight) {this.weight = weight;}


    @Override
    public String toString() {
        return " Pokemon: id =" + id + ", name =" + name + ", type =" + type + ", baseExperience =" + baseExperience + ", order =" + order + ", weight =" + weight + ".";
    }

    public Pokemon() {
    }
}


