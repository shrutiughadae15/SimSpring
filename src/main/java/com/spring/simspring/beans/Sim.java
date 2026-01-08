package com.spring.simspring.beans;

import org.springframework.stereotype.Component;

@Component
public class Sim {

    private String name;
    private String number;

    // ✅ No-arg constructor (MANDATORY)
    public Sim() {
    }

    // Optional parameterized constructor
    public Sim(String name, String number) {
        this.name = name;
        this.number = number;
    }

    public void Calling() {
        System.out.println("Calling " + name);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getNumber() {
        return number;
    }

    public void setNumber(String number) {
        this.number = number;
    }

    @Override
    public String toString() {
        return "Sim{" +
                "name='" + name + '\'' +
                ", number='" + number + '\'' +
                '}';
    }
}
