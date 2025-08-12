package com.qa;

public class Circle extends Shape{


    private double radius;

    public Circle(String name, String colour, double x, double y, double radius) {
        super(name, colour, x, y);
        this.radius = radius;
    }

    public double getRadius() {
        return radius;
    }

    public void setRadius(double radius) {
        this.radius = radius;
    }

    @Override
    public String toString() {
        return "Circle{" +
                "radius=" + radius +
                '}';
    }

    @Override
    public double getArea() {
        double area = Math.PI radius
        return 0;
    }

    @Override
    public Point getCentrePoint() {
        return null;
    }


}
