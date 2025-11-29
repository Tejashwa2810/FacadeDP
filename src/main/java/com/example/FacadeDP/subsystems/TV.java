package com.example.FacadeDP.subsystems;

public class TV {
    public void on() {
        System.out.println("TV is ON");
    }

    public void off() {
        System.out.println("TV is OFF");
    }

    public void setInput(String source) {
        System.out.println("TV input set to " + source);
    }
}
