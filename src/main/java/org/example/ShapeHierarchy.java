package org.example;

public abstract class ShapeHierarchy {

    public abstract double area();
    public abstract double perimeter();

    public String describe() {
        return getClass().getSimpleName() + ": area=" + area() + ", perimeter=" + perimeter();
    }
}

class Circle extends ShapeHierarchy {
    private double radius;

    public Circle(double radius) {
        this.radius = radius;
    }

    @Override
    public double area() {
        return Math.PI * radius * radius;
    }

    @Override
    public double perimeter() {
        return 2 * Math.PI * radius;
    }
}

class Rectangle extends ShapeHierarchy {
    private double width;
    private double height;

    public Rectangle(double width, double height) {
        this.width = width;
        this.height = height;
    }

    // INTENTIONALLY MISSING @Override annotations
    public double area() {
        return width * height;
    }

    public double perimeter() {
        return 2 * (width + height);
    }

    // vague parameter names -- rename candidates
    public boolean fitsInside(double x, double y) {
        return width <= x && height <= y;
    }
}

class Triangle extends ShapeHierarchy {
    private double a, b, c;                       // short field names -- rename candidates

    public Triangle(double a, double b, double c) {
        this.a = a;
        this.b = b;
        this.c = c;
    }

    @Override
    public double area() {
        double s = (a + b + c) / 2;
        return Math.sqrt(s * (s - a) * (s - b) * (s - c));  // complex expression -- extract method candidate
    }

    @Override
    public double perimeter() {
        return a + b + c;
    }
}
