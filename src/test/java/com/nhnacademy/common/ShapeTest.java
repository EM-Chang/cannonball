package com.nhnacademy.common;

import com.nhnacademy.common.geometry.Point;
import com.nhnacademy.common.geometry.Shape;
import java.lang.reflect.Modifier;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ShapeTest {

    private static final double TOLERANCE = 1e-6;

    @Test
    void shape_isAbstract() {
        assertTrue(Modifier.isAbstract(Shape.class.getModifiers()));
    }

    @Test
    void subclasses_canBeCreated() {
        Circle circle = new Circle(new Point(0, 0), 2);
        Rectangle rectangle = new Rectangle(new Point(1, 1), 3, 4);

        assertNotNull(circle);
        assertNotNull(rectangle);
    }

    @Test
    void getArea_computesExpectedValues() {
        Shape circle = new Circle(new Point(0, 0), 2);
        Shape rectangle = new Rectangle(new Point(0, 0), 3, 4);

        assertEquals(Math.PI * 4, circle.getArea(), TOLERANCE);
        assertEquals(12, rectangle.getArea(), TOLERANCE);
    }

    @Test
    void getPerimeter_computesExpectedValues() {
        Shape circle = new Circle(new Point(0, 0), 2);
        Shape rectangle = new Rectangle(new Point(0, 0), 3, 4);

        assertEquals(2 * Math.PI * 2, circle.getPerimeter(), TOLERANCE);
        assertEquals(14, rectangle.getPerimeter(), TOLERANCE);
    }

    @Test
    void polymorphism_handlesMultipleShapes() {
        Shape[] shapes = {
                new Circle(new Point(0, 0), 1),
                new Rectangle(new Point(0, 0), 2, 3)
        };

        double totalArea = 0;
        for (Shape shape : shapes) {
            totalArea += shape.getArea();
        }

        assertEquals(Math.PI + 6, totalArea, TOLERANCE);
    }

    private static final class Circle extends Shape {
        private final double radius;

        private Circle(Point center, double radius) {
            this.position = center;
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

        @Override
        public String getShapeType() {
            return "Circle";
        }
    }

    private static final class Rectangle extends Shape {
        private final double width;
        private final double height;

        private Rectangle(Point position, double width, double height) {
            this.position = position;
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

        @Override
        public String getShapeType() {
            return "Rectangle";
        }
    }
}
