package com.qa;

public class Rectangle extends Shape {

    private double height;
    private double width;

    public Rectangle(String name, String colour, double x, double y, double height, double width) {
        super(name, colour, x, y);
        this.height = height;
        this.width = width;
    }

    @Override
    public String toString() {
        return "Rectangle{" +
                "height=" + height +
                ", width=" + width +
                '}';
    }

    @Override
    public double getArea() {
        double area =  width * height;
        return area;
    }

    @Override
    public Point getCentrePoint() {
        double centrex = getX() + width/2;
        double centrey =+ getY() + height/2;
        return new Point(centrex, centrey);
    }

    public boolean isShape(){

        if (height == width){
            return true;
        }
        else
            return false;
    }


}
