package com.qa;

public class Main {

    public static void main(String[] args) {
        Rectangle r1 = new Rectangle("square","red", 4,8,10,20);
        System.out.println(r1.toString());
        System.out.println(r1.getArea());
        System.out.println(r1.getCentrePoint());
    }
}
