package com.example.project;

import java.util.ArrayList;

public class ShapeHierarchy {
    public static void main(String[] args) {
        // TODO: create a list/array of shapes and print each area (polymorphism)
        ArrayList<Shape> shapes = new ArrayList<>();

        shapes.add(new Circle(3));
        shapes.add(new Rectangle(5,4));
        shapes.add(new Triangle(6,8));
        shapes.add(new Circle(-1));

        for(int i = 0; i< shapes.size() ; i++){
            System.out.println("Área: " + shapes.get(i).getArea());
        }
    }
}
