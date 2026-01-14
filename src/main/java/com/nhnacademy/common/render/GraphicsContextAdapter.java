package com.nhnacademy.common.render;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Paint;

public class GraphicsContextAdapter implements DrawingContext {
    private final GraphicsContext graphicsContext;

    public GraphicsContextAdapter(GraphicsContext graphicsContext) {
        if (graphicsContext == null) {
            throw new IllegalArgumentException("graphicsContext must not be null");
        }
        this.graphicsContext = graphicsContext;
    }

    @Override
    public void clearRect(double x, double y, double width, double height) {
        graphicsContext.clearRect(x, y, width, height);
    }

    @Override
    public void setFill(Paint paint) {
        graphicsContext.setFill(paint);
    }

    @Override
    public void setStroke(Paint paint) {
        graphicsContext.setStroke(paint);
    }

    @Override
    public void fillOval(double x, double y, double width, double height) {
        graphicsContext.fillOval(x, y, width, height);
    }

    @Override
    public void strokeOval(double x, double y, double width, double height) {
        graphicsContext.strokeOval(x, y, width, height);
    }
}
