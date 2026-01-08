package com.spring.simspring.model;

import com.spring.simspring.beans.Sim;

public class User {
    private String name;
    private String address;
    private String Sim;

    public User(String name, String address) {
        this.name = name;
        this.address = address;
    }

    public User() {
        this.name=name;
    }

    @Override
    public String toString() {
        return "User{" +
                "name='" + name + '\'' +
                ", address='" + address + '\'' +
                ", Sim='" + Sim.toString()+ '\'' +
                '}';
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getSim() {
        return Sim;
    }

    public void setSim(String sim) {
        Sim = sim;
    }


    public void setsim(Sim jio) {
    }
}
