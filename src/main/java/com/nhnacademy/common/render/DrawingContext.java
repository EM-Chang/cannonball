package com.nhnacademy.common.render;

import javafx.scene.paint.Paint;

public interface DrawingContext {
    void clearRect(double x, double y, double width, double height);
    void setFill(Paint paint);
    void setStroke(Paint paint);
    void fillRect(double x, double y, double width, double height);
    void fillOval(double x, double y, double width, double height);
    void strokeOval(double x, double y, double width, double height);
    void fillPolygon(double[] xPoints, double[] yPoints, int nPoints);
    void strokePolygon(double[] xPoints, double[] yPoints, int nPoints);
}
