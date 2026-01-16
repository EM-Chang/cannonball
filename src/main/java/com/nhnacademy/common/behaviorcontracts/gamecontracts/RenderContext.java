package com.nhnacademy.common.behaviorcontracts.gamecontracts;

import javafx.scene.paint.Paint;

public interface RenderContext {
    void clearRect(double x, double y, double width, double height);
    void setFill(Paint paint);
    void setStroke(Paint paint);
    void fillRect(double x, double y, double width, double height);
    void fillOval(double x, double y, double width, double height);
    void strokeOval(double x, double y, double width, double height);
    void fillPolygon(double[] xPoints, double[] yPoints, int nPoints);
    void strokePolygon(double[] xPoints, double[] yPoints, int nPoints);
    void strokeLine(double x1, double y1, double x2, double y2);
    void strokeRect(double x, double y, double width, double height);
    void setFont(javafx.scene.text.Font font);
    void setTextAlign(javafx.scene.text.TextAlignment alignment);
    void fillText(String text, double x, double y);
}
