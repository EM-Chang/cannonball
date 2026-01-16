package com.nhnacademy.games.cannonPlay;

import com.nhnacademy.common.geometry.Point;
import com.nhnacademy.common.geometry.Vector2D;
import com.nhnacademy.common.behaviorcontracts.gamecontracts.RenderContext;
import com.nhnacademy.common.world.Balls.Projectile;
import com.nhnacademy.common.world.Balls.Projectile.ProjectileType;
import javafx.scene.paint.Color;

public class Cannon {
    private static final double MIN_ANGLE = -Math.PI / 2.0;
    private static final double MAX_ANGLE = 0.0;
    private static final double MIN_POWER = 100.0;
    private static final double MAX_POWER = 1000.0;
    private static final long MAX_CHARGE_MS = 2000;
    private static final double BASE_RADIUS = 18.0;
    private static final double POWER_GAUGE_WIDTH = 200.0;
    private static final double POWER_GAUGE_HEIGHT = 10.0;

    private double x;
    private double y;
    private double angle;
    private double power = MIN_POWER;
    private double barrelLength = 40.0;
    private double barrelWidth = 12.0;
    private boolean isCharging;
    private long chargeStartTime;

    public Cannon(double x, double y) {
        this.x = x;
        this.y = y;
        this.angle = -Math.PI / 4.0;
    }

    public void paint(RenderContext gc) {
        if (gc == null) {
            throw new IllegalArgumentException("graphicsContext must not be null");
        }

        double chargeLevel = getChargeLevel();
        Color baseColor = Color.rgb(
                (int) (255 * chargeLevel),
                (int) (255 * (1 - chargeLevel)),
                80
        );

        gc.setFill(baseColor);
        gc.fillOval(x - BASE_RADIUS, y - BASE_RADIUS, BASE_RADIUS * 2, BASE_RADIUS * 2);

        drawBarrel(gc, baseColor);
        drawAimLine(gc);
        drawPowerGauge(gc, chargeLevel);
    }

    public void startCharging() {
        if (!isCharging) {
            isCharging = true;
            chargeStartTime = System.currentTimeMillis();
        }
    }

    public void stopCharging() {
        if (!isCharging) {
            return;
        }
        power = MIN_POWER + (MAX_POWER - MIN_POWER) * getChargeLevel();
        isCharging = false;
    }

    public double getChargeLevel() {
        if (!isCharging) {
            return (power - MIN_POWER) / (MAX_POWER - MIN_POWER);
        }
        long elapsed = System.currentTimeMillis() - chargeStartTime;
        double level = Math.min(1.0, elapsed / (double) MAX_CHARGE_MS);
        return Math.max(0.0, level);
    }

    public Projectile fire() {
        Point muzzle = getBarrelEnd();
        Vector2D velocity = new Vector2D(Math.cos(angle) * power, Math.sin(angle) * power);
        return new Projectile(muzzle, velocity, ProjectileType.NORMAL);
    }

    public void adjustAngle(double delta) {
        angle = clamp(angle + delta, MIN_ANGLE, MAX_ANGLE);
    }

    public void setAngle(double angle) {
        this.angle = clamp(angle, MIN_ANGLE, MAX_ANGLE);
    }

    public double getAngle() {
        return angle;
    }

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

    public Point getPosition() {
        return new Point(x, y);
    }

    public void setPower(double power) {
        this.power = clamp(power, MIN_POWER, MAX_POWER);
    }

    public double getPower() {
        return power;
    }

    public void setBarrelSize(double length, double width) {
        if (length <= 0 || width <= 0) {
            throw new IllegalArgumentException("barrel size must be > 0");
        }
        this.barrelLength = length;
        this.barrelWidth = width;
    }

    private void drawBarrel(RenderContext gc, Color baseColor) {
        double halfWidth = barrelWidth / 2.0;
        Vector2D dir = new Vector2D(Math.cos(angle), Math.sin(angle));
        Vector2D perp = new Vector2D(-dir.getY(), dir.getX());
        Point baseLeft = new Point(x, y).add(perp.multiply(-halfWidth));
        Point baseRight = new Point(x, y).add(perp.multiply(halfWidth));
        Point tip = getBarrelEnd();
        Point tipLeft = tip.add(perp.multiply(-halfWidth));
        Point tipRight = tip.add(perp.multiply(halfWidth));

        gc.setFill(baseColor.darker());
        gc.fillPolygon(
                new double[]{baseLeft.getX(), baseRight.getX(), tipRight.getX(), tipLeft.getX()},
                new double[]{baseLeft.getY(), baseRight.getY(), tipRight.getY(), tipLeft.getY()},
                4
        );
    }

    private void drawAimLine(RenderContext gc) {
        gc.setStroke(Color.color(1, 1, 1, 0.5));
        double step = 12.0;
        Vector2D dir = new Vector2D(Math.cos(angle), Math.sin(angle));
        Point start = getBarrelEnd();
        for (int i = 0; i < 10; i++) {
            Point a = start.add(dir.multiply(i * step));
            Point b = start.add(dir.multiply(i * step + (step / 2.0)));
            gc.strokeLine(a.getX(), a.getY(), b.getX(), b.getY());
        }
    }

    private void drawPowerGauge(RenderContext gc, double chargeLevel) {
        double gaugeX = x - (POWER_GAUGE_WIDTH / 2.0);
        double gaugeY = y + BASE_RADIUS + 10.0;
        gc.setFill(Color.GRAY);
        gc.fillRect(gaugeX, gaugeY, POWER_GAUGE_WIDTH, POWER_GAUGE_HEIGHT);
        gc.setFill(Color.LIMEGREEN);
        gc.fillRect(gaugeX, gaugeY, POWER_GAUGE_WIDTH * chargeLevel, POWER_GAUGE_HEIGHT);
    }

    private Point getBarrelEnd() {
        return new Point(
                x + (Math.cos(angle) * barrelLength),
                y + (Math.sin(angle) * barrelLength)
        );
    }

    private double clamp(double value, double min, double max) {
        return Math.max(min, Math.min(value, max));
    }
}
