package com.nhnacademy.common.render;

import com.nhnacademy.common.behaviorcontracts.gamecontracts.RenderContext;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Paint;

public class GraphicsContextAdapter implements RenderContext {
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
    public void fillRect(double x, double y, double width, double height) {
        graphicsContext.fillRect(x, y, width, height);
    }

    @Override
    public void fillOval(double x, double y, double width, double height) {
        graphicsContext.fillOval(x, y, width, height);
    }

    @Override
    public void strokeOval(double x, double y, double width, double height) {
        graphicsContext.strokeOval(x, y, width, height);
    }

    @Override
    public void fillPolygon(double[] xPoints, double[] yPoints, int nPoints) {
        graphicsContext.fillPolygon(xPoints, yPoints, nPoints);
    }

    @Override
    public void strokePolygon(double[] xPoints, double[] yPoints, int nPoints) {
        graphicsContext.strokePolygon(xPoints, yPoints, nPoints);
    }

    @Override
    public void strokeLine(double x1, double y1, double x2, double y2) {
        graphicsContext.strokeLine(x1, y1, x2, y2);
    }

    @Override
    public void strokeRect(double x, double y, double width, double height) {
        graphicsContext.strokeRect(x, y, width, height);
    }

    @Override
    public void setFont(javafx.scene.text.Font font) {
        graphicsContext.setFont(font);
    }

    @Override
    public void setTextAlign(javafx.scene.text.TextAlignment alignment) {
        graphicsContext.setTextAlign(alignment);
    }

    @Override
    public void fillText(String text, double x, double y) {
        graphicsContext.fillText(text, x, y);
    }
}
