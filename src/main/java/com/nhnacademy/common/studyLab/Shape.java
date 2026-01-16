package com.nhnacademy.common.studyLab;

import com.nhnacademy.common.geometry.Point;
import com.nhnacademy.common.geometry.Vector2D;

public abstract class Shape {
    protected Point position;

    // 추상 메서드 - 구현 없음
    public abstract double getArea();

    // 추상 메서드 - 구현 없음
    public abstract double getPerimeter();

    // 추상 메서드 - 구현 없음
    public abstract String getShapeType();

    // 구체 메서드 - 구현 있음
    public Point getPosition() {
        return position;
    }

    // 구체 메서드 - 구현 있음
    public void moveTo(Point newPosition) {
        if (newPosition == null) {
            throw new IllegalArgumentException("newPosition must not be null");
        }
        this.position = newPosition;
    }

    // 구체 메서드 - 구현 있음
    public void moveBy(Vector2D delta) {
        if (delta == null) {
            throw new IllegalArgumentException("delta must not be null");
        }
        if (position == null) {
            throw new IllegalStateException("position must be initialized before moveBy");
        }
        this.position = new Point(
                position.getX() + delta.getX(),
                position.getY() + delta.getY()
        );
    }
}
