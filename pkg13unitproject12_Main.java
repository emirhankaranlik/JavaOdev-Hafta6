/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package pkg13unitproject12;

import java.util.Date;

public class Main {
    public static void main(String[] args) {
        // --- 13.11: Octagon Oluşturma, Klonlama ve Karşılaştırma ---
        Octagon octagon1 = new Octagon(5);
        System.out.printf("Octagon 1 Alan: %.2f%n", octagon1.getArea());
        System.out.printf("Octagon 1 Çevre: %.2f%n", octagon1.getPerimeter());

        // clone() metodu ile yeni nesne oluşturma
        Octagon octagon2 = (Octagon) octagon1.clone();

        // compareTo() metodu ile karşılaştırma
        int compareResult = octagon1.compareTo(octagon2);
        if (compareResult == 0) {
            System.out.println("compareTo sonucu: " + compareResult + " (İki sekizgen eşittir)");
        } else if (compareResult > 0) {
            System.out.println("compareTo sonucu: " + compareResult + " (octagon1 daha büyüktür)");
        } else {
            System.out.println("compareTo sonucu: " + compareResult + " (octagon1 daha küçüktür)");
        }

        // --- 13.12: GeometricObject Dizisinin Alan Toplamı (sumArea) ---
        GeometricObject[] objects = {
            new Circle(2),
            new Circle(3),
            new Rectangle(2, 4),
            new Rectangle(3, 5),
            octagon1
        };

        System.out.printf("%nTüm geometrik nesnelerin toplam alanı: %.2f%n", sumArea(objects));
    }

    public static double sumArea(GeometricObject[] a) {
        double totalArea = 0;
        for (GeometricObject obj : a) {
            totalArea += obj.getArea();
        }
        return totalArea;
    }
}

// --- Soyut Üst Sınıf ---
abstract class GeometricObject {
    private String color = "white";
    private boolean filled;
    private Date dateCreated;

    protected GeometricObject() {
        dateCreated = new Date();
    }

    protected GeometricObject(String color, boolean filled) {
        dateCreated = new Date();
        this.color = color;
        this.filled = filled;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public boolean isFilled() {
        return filled;
    }

    public void setFilled(boolean filled) {
        this.filled = filled;
    }

    public Date getDateCreated() {
        return dateCreated;
    }

    @Override
    public String toString() {
        return "created on " + dateCreated + "\ncolor: " + color + " and filled: " + filled;
    }

    public abstract double getArea();

    public abstract double getPerimeter();
}

// --- Octagon Sınıfı (13.11) ---
class Octagon extends GeometricObject implements Comparable<Octagon>, Cloneable {
    private double side;

    public Octagon() {
        this.side = 0;
    }

    public Octagon(double side) {
        this.side = side;
    }

    public double getSide() {
        return side;
    }

    public void setSide(double side) {
        this.side = side;
    }

    @Override
    public double getArea() {
        return (2 + 4 / Math.sqrt(2)) * side * side;
    }

    @Override
    public double getPerimeter() {
        return 8 * side;
    }

    @Override
    public int compareTo(Octagon o) {
        return Double.compare(this.side, o.side);
    }

    @Override
    public Object clone() {
        try {
            return super.clone();
        } catch (CloneNotSupportedException ex) {
            return null;
        }
    }
}

// --- sumArea Testi İçin Yardımcı Alt Sınıflar (13.12) ---
class Circle extends GeometricObject {
    private double radius;

    public Circle(double radius) {
        this.radius = radius;
    }

    @Override
    public double getArea() {
        return Math.PI * radius * radius;
    }

    @Override
    public double getPerimeter() {
        return 2 * Math.PI * radius;
    }
}

class Rectangle extends GeometricObject {
    private double width;
    private double height;

    public Rectangle(double width, double height) {
        this.width = width;
        this.height = height;
    }

    @Override
    public double getArea() {
        return width * height;
    }

    @Override
    public double getPerimeter() {
        return 2 * (width + height);
    }
}
