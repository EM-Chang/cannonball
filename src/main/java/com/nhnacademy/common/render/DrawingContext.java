package com.nhnacademy.common.render;

import javafx.scene.paint.Paint;

public interface DrawingContext {
    void clearRect(double x, double y, double width, double height);
    void setFill(Paint paint);
    void setStroke(Paint paint);
    void fillOval(double x, double y, double width, double height);
    void strokeOval(double x, double y, double width, double height);
}
