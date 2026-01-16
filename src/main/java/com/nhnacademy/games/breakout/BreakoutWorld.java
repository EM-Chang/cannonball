package com.nhnacademy.games.breakout;

import com.nhnacademy.common.behaviorcontracts.worldcontracts.Boundable;
import com.nhnacademy.common.behaviorcontracts.worldcontracts.Breakable;
import com.nhnacademy.common.behaviorcontracts.gamecontracts.BreakoutGameContext;
import com.nhnacademy.common.behaviorcontracts.worldcontracts.Collidable;
import com.nhnacademy.common.behaviorcontracts.worldcontracts.Exploding;
import com.nhnacademy.common.behaviorcontracts.worldcontracts.Paintable;
import com.nhnacademy.common.behaviorcontracts.worldcontracts.PowerUpProvider;
import com.nhnacademy.common.behaviorcontracts.worldcontracts.PowerUpProvider.PowerUpType;
import com.nhnacademy.common.geometry.Bounds;
import com.nhnacademy.common.geometry.Point;
import com.nhnacademy.common.geometry.Vector2D;
import com.nhnacademy.common.behaviorcontracts.gamecontracts.RenderContext;
import com.nhnacademy.common.world.Balls.Ball;
import com.nhnacademy.common.world.staticForWorld.ExplodingBrick;
import com.nhnacademy.common.world.staticForWorld.MultiHitBrick;
import com.nhnacademy.common.world.Balls.PowerUp;
import com.nhnacademy.common.world.staticForWorld.PowerUpBrick;
import com.nhnacademy.common.world.staticForWorld.SimpleBrick;
import com.nhnacademy.common.world.staticForWorld.UnbreakableBrick;
import java.util.ArrayList;
import java.util.List;
import javafx.scene.paint.Color;

public class BreakoutWorld implements BreakoutGameContext {
    private static final double WALL_THICKNESS = 20;

    private final int width;
    private final int height;

    private final List<UnbreakableBrick> walls;
    private final List<Breakable> bricks;
    private final List<Ball> balls;
    private final List<PowerUp> powerUps;
    private final List<ExplosionEffect> explosions;
    private BreakoutPaddle paddle;

    private int score = 0;

    public BreakoutWorld(int width, int height) {
        if (width <= 0 || height <= 0) {
            throw new IllegalArgumentException("width and height must be > 0");
        }
        this.width = width;
        this.height = height;
        this.walls = new ArrayList<>();
        this.bricks = new ArrayList<>();
        this.balls = new ArrayList<>();
        this.powerUps = new ArrayList<>();
        this.explosions = new ArrayList<>();
        createWalls();
    }

    public void setPaddle(BreakoutPaddle paddle) {
        if (paddle == null) {
            throw new IllegalArgumentException("paddle must not be null");
        }
        this.paddle = paddle;
        this.paddle.setBounds(0, width);
    }

    public List<Ball> getBalls() {
        return new ArrayList<>(balls);
    }

    public List<Breakable> getBricks() {
        return new ArrayList<>(bricks);
    }

    public List<UnbreakableBrick> getWalls() {
        return new ArrayList<>(walls);
    }

    public List<PowerUp> getPowerUps() {
        return new ArrayList<>(powerUps);
    }

    public int getScore() {
        return score;
    }

    public void addBall(Ball ball) {
        if (ball == null) {
            throw new IllegalArgumentException("ball must not be null");
        }
        balls.add(ball);
    }

    public void clearBalls() {
        balls.clear();
    }

    public void removeBall(Ball ball) {
        if (ball == null) {
            throw new IllegalArgumentException("ball must not be null");
        }
        balls.remove(ball);
    }

    public void removeBallsBelow(double y) {
        balls.removeIf(ball -> ball.getY() > y);
    }

    public void createPaddle(double x, double y) {
        setPaddle(new BreakoutPaddle(new Point(x, y), 100, 20, Color.BLUE, 0.1));
    }

    public void createBall(double x, double y) {
        Ball ball = new Ball(x, y, 10);
        ball.setVelocity(Vector2D.zero());
        balls.add(ball);
    }

    public void launchBall() {
        if (balls.isEmpty()) {
            return;
        }
        Ball ball = balls.get(0);
        if (ball.getVelocity().magnitude() == 0) {
            ball.setVelocity(new Vector2D(0, -200));
        }
    }

    public void addBrick(Breakable brick) {
        if (brick == null) {
            throw new IllegalArgumentException("brick must not be null");
        }
        bricks.add(brick);
    }

    public void clearBricks() {
        bricks.clear();
    }

    public BreakoutPaddle getPaddle() {
        return paddle;
    }

    public void createLevel(int level) {
        bricks.clear();
        balls.clear();
        powerUps.clear();
        explosions.clear();
        createWalls();
        createBricks(level);
        if (paddle == null) {
            setPaddle(new BreakoutPaddle(new Point(width / 2.0 - 50, height - 40),
                    100, 20, Color.BLUE, 0.1));
        }
        if (balls.isEmpty()) {
            Ball ball = new Ball(width / 2.0, height - 60, 10);
            ball.setVelocity(new Vector2D(0, -200));
            balls.add(ball);
        }
    }

    public void createLevel(LevelManager.LevelConfig config) {
        if (config == null) {
            throw new IllegalArgumentException("config must not be null");
        }
        bricks.clear();
        balls.clear();
        powerUps.clear();
        explosions.clear();
        createWalls();
        createBricks(config);
        if (paddle == null) {
            setPaddle(new BreakoutPaddle(new Point(width / 2.0 - 50, height - 40),
                    100, 20, Color.BLUE, 0.1));
        }
        if (balls.isEmpty()) {
            Ball ball = new Ball(width / 2.0, height - 60, 10);
            ball.setVelocity(new Vector2D(0, -200 * config.getBallSpeedMultiplier()));
            balls.add(ball);
        }
    }

    public void createWalls() {
        walls.clear();
        walls.add(new UnbreakableBrick(-WALL_THICKNESS, -WALL_THICKNESS,
                width + (2 * WALL_THICKNESS), WALL_THICKNESS, Color.GRAY));
        walls.add(new UnbreakableBrick(-WALL_THICKNESS, 0,
                WALL_THICKNESS, height, Color.GRAY));
        walls.add(new UnbreakableBrick(width, 0,
                WALL_THICKNESS, height, Color.GRAY));
    }

    public void createBricks(int level) {
        if (level <= 0) {
            throw new IllegalArgumentException("level must be >= 1");
        }
        bricks.clear();

        int rows = 3 + Math.min(2, level - 1);
        int cols = 8;
        double brickWidth = (width - (2 * WALL_THICKNESS)) / (double) cols;
        double brickHeight = 20;
        double startX = WALL_THICKNESS;
        double startY = WALL_THICKNESS + 40;

        for (int row = 0; row < rows; row++) {
            for (int col = 0; col < cols; col++) {
                double x = startX + (col * brickWidth);
                double y = startY + (row * brickHeight);
                if (row == 0) {
                    bricks.add(new ExplodingBrick(x, y, brickWidth - 4, brickHeight - 4,
                            Color.ORANGE, 50, 60, 1));
                } else if (row == 1) {
                    bricks.add(new PowerUpBrick(x, y, brickWidth - 4, brickHeight - 4,
                            Color.GREEN, 30, PowerUpType.WIDER_PADDLE, 1.0));
                } else if (row == 2) {
                    bricks.add(new MultiHitBrick(x, y, brickWidth - 4, brickHeight - 4,
                            Color.RED, 40, 3));
                } else {
                    bricks.add(new SimpleBrick(x, y, brickWidth - 4, brickHeight - 4,
                            Color.LIGHTBLUE, 20));
                }
            }
        }
    }

    public void createBricks(LevelManager.LevelConfig config) {
        bricks.clear();

        int rows = config.getRows();
        int cols = config.getCols();
        double brickWidth = (width - (2 * WALL_THICKNESS)) / (double) cols;
        double brickHeight = 20;
        double startX = WALL_THICKNESS;
        double startY = WALL_THICKNESS + 40;

        for (int row = 0; row < rows; row++) {
            for (int col = 0; col < cols; col++) {
                double x = startX + (col * brickWidth);
                double y = startY + (row * brickHeight);
                Class<? extends Breakable> type = selectBrickType(config);
                bricks.add(createBrick(type, x, y, brickWidth - 4, brickHeight - 4));
            }
        }
    }

    private Class<? extends Breakable> selectBrickType(LevelManager.LevelConfig config) {
        double random = Math.random();
        double cumulative = 0;

        for (var entry : config.getBrickProbabilities().entrySet()) {
            cumulative += entry.getValue();
            if (random < cumulative) {
                return entry.getKey();
            }
        }

        return SimpleBrick.class;
    }

    private Breakable createBrick(Class<? extends Breakable> type,
                                  double x, double y, double width, double height) {
        if (type == null) {
            return new SimpleBrick(x, y, width, height, Color.LIGHTBLUE, 20);
        }
        if (type.equals(SimpleBrick.class)) {
            return new SimpleBrick(x, y, width, height, Color.LIGHTBLUE, 20);
        }
        if (type.equals(MultiHitBrick.class)) {
            return new MultiHitBrick(x, y, width, height, Color.RED, 40, 3);
        }
        if (type.equals(ExplodingBrick.class)) {
            return new ExplodingBrick(x, y, width, height, Color.ORANGE, 50, 60, 1);
        }
        if (type.equals(PowerUpBrick.class)) {
            return new PowerUpBrick(x, y, width, height, Color.GREEN, 30,
                    PowerUpType.WIDER_PADDLE, 0.3);
        }
        return new SimpleBrick(x, y, width, height, Color.LIGHTBLUE, 20);
    }

    public void update(double deltaTime) {
        if (paddle != null) {
            paddle.move(deltaTime);
        }

        for (Ball ball : balls) {
            ball.move(deltaTime);
        }

        for (PowerUp powerUp : powerUps) {
            powerUp.move(deltaTime);
        }

        for (ExplosionEffect explosion : explosions) {
            explosion.update(deltaTime);
        }
        explosions.removeIf(ExplosionEffect::isFinished);

        handleCollisions();

        bricks.removeIf(Breakable::isBroken);
        powerUps.removeIf(PowerUp::isCollected);
    }

    public void handleCollisions() {
        for (Ball ball : balls) {
            for (UnbreakableBrick wall : walls) {
                if (ball.getBounds().intersects(wall.getBounds())) {
                    ball.handleCollision(wall);
                }
            }

            if (paddle != null && ball.getBounds().intersects(paddle.getBounds())) {
                reflectFromPaddle(ball, paddle);
            }

            for (Breakable brick : new ArrayList<>(bricks)) {
                if (brick instanceof Boundable) {
                    Bounds bounds = ((Boundable) brick).getBounds();
                    if (ball.getBounds().intersects(bounds)) {
                        if (brick instanceof Collidable) {
                            ball.handleCollision((Collidable) brick);
                        } else {
                            ball.setVelocity(ball.getVelocity().multiply(-1));
                        }
                        brick.hit(1);
                        if (brick.isBroken()) {
                            handleBrickDestruction(brick);
                        }
                    }
                }
            }
        }

        if (paddle != null) {
            for (PowerUp powerUp : powerUps) {
                if (!powerUp.isCollected()
                        && powerUp.getBounds().intersects(paddle.getBounds())) {
                    powerUp.applyEffect(this);
                }
            }
        }
    }

    private void reflectFromPaddle(Ball ball, BreakoutPaddle paddle) {
        double angle = paddle.calculateReflectionAngle(ball);
        double speed = ball.getVelocity().magnitude();
        Vector2D velocity = new Vector2D(
                speed * Math.sin(angle),
                -Math.abs(speed * Math.cos(angle))
        );
        ball.setVelocity(velocity);
    }

    public void handleBrickDestruction(Breakable brick) {
        score += brick.getPoints();

        if (brick instanceof Exploding) {
            Exploding exploding = (Exploding) brick;
            createExplosion(exploding);
            applyExplosionDamage(exploding, brick);
        }

        if (brick instanceof PowerUpProvider) {
            PowerUpProvider provider = (PowerUpProvider) brick;
            if (provider.shouldDropPowerUp()) {
                createPowerUp(brick, provider.getPowerUpType());
            }
        }
    }

    private void createExplosion(Exploding exploding) {
        if (exploding instanceof Boundable) {
            Bounds bounds = ((Boundable) exploding).getBounds();
            double centerX = bounds.getMinX() + (bounds.getWidth() / 2.0);
            double centerY = bounds.getMinY() + (bounds.getHeight() / 2.0);
            explosions.add(new ExplosionEffect(centerX, centerY, exploding.getExplosionRadius()));
        }
    }

    private void applyExplosionDamage(Exploding exploding, Breakable source) {
        if (!(exploding instanceof Boundable)) {
            return;
        }
        Bounds bounds = ((Boundable) exploding).getBounds();
        double centerX = bounds.getMinX() + (bounds.getWidth() / 2.0);
        double centerY = bounds.getMinY() + (bounds.getHeight() / 2.0);
        double radius = exploding.getExplosionRadius();

        List<Breakable> snapshot = new ArrayList<>(bricks);
        for (Breakable brick : snapshot) {
            if (brick == source) {
                continue;
            }
            if (brick instanceof Boundable) {
                Bounds brickBounds = ((Boundable) brick).getBounds();
                double brickCenterX = brickBounds.getMinX() + (brickBounds.getWidth() / 2.0);
                double brickCenterY = brickBounds.getMinY() + (brickBounds.getHeight() / 2.0);
                double dx = brickCenterX - centerX;
                double dy = brickCenterY - centerY;
                double distance = Math.sqrt((dx * dx) + (dy * dy));
                if (distance <= radius) {
                    brick.hit(exploding.getExplosionDamage());
                    if (brick.isBroken()) {
                        handleBrickDestruction(brick);
                    }
                }
            }
        }
    }

    private void createPowerUp(Breakable brick, PowerUpType type) {
        if (brick instanceof Boundable) {
            Bounds bounds = ((Boundable) brick).getBounds();
            double centerX = bounds.getMinX() + (bounds.getWidth() / 2.0);
            double centerY = bounds.getMinY() + (bounds.getHeight() / 2.0);
            powerUps.add(new PowerUp(centerX, centerY, type));
        }
    }

    public void paint(RenderContext gc) {
        if (gc == null) {
            throw new IllegalArgumentException("graphicsContext must not be null");
        }
        for (UnbreakableBrick wall : walls) {
            wall.paint(gc);
        }
        for (Breakable brick : bricks) {
            if (brick instanceof Paintable) {
                ((Paintable) brick).paint(gc);
            }
        }
        if (paddle != null) {
            paddle.paint(gc);
        }
        for (Ball ball : balls) {
            ball.paint(gc);
        }
        for (PowerUp powerUp : powerUps) {
            powerUp.paint(gc);
        }
        for (ExplosionEffect explosion : explosions) {
            explosion.paint(gc);
        }
    }

    @Override
    public void expandPaddle(double factor, double duration) {
        // TODO: adjust paddle size when BreakoutPaddle supports resizing.
    }

    @Override
    public void createMultiBalls() {
        // TODO: spawn extra balls using current paddle/ball state.
    }

    @Override
    public void addLife() {
        // TODO: track lives.
    }

    @Override
    public void enableLaser(double duration) {
        // TODO: enable laser effect.
    }

    @Override
    public void slowBall(double duration) {
        // TODO: adjust ball speed.
    }

    @Override
    public void enableStickyPaddle(double duration) {
        // TODO: implement sticky paddle behavior.
    }
}
