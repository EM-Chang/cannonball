package com.nhnacademy.common.geometry;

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
        this.position = newPosition;
    }

    // 구체 메서드 - 구현 있음
    public void moveBy(Vector2D delta) {
        this.position = new Point(
                position.getX() + delta.getX(),
                position.getY() + delta.getY()
        );
    }
}
