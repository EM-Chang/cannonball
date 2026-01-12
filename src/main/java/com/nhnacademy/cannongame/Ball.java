package com.nhnacademy.cannongame;

import lombok.NoArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@NoArgsConstructor
public class Ball {
    @Setter
    private double x;
    @Setter
    private double y;
    private double radius;

    public Ball(double x, double y, double radius) {
        this.x = x;
        this.y = y;
        setRadius(radius);
    }

    public void setRadius(double radius) {
        if (radius < 0) {
            throw new IllegalArgumentException("radius must be >= 0");
        }
        this.radius = radius;
    }
}
