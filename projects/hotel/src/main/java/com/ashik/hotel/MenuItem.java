package com.ashik.hotel;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="menu")
public class MenuItem {

    @Id
    private int id;
    private String name;
    private int price;
    public MenuItem(){}

    public MenuItem(int id,String name,int price){
        this.id=id;
        this.name=name;
        this.price=price;
    }

    public int getId() {return id;}
    public String getName(){return name;}
    public int getPrice(){return price;}
}
