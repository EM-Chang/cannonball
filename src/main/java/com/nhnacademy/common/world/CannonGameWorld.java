package com.nhnacademy.common.world;

import com.nhnacademy.common.externalEffect.PhysicsWorld;
import com.nhnacademy.common.geometry.Point;
import com.nhnacademy.common.behaviorcontracts.gamecontracts.RenderContext;
import com.nhnacademy.common.world.Balls.Projectile;
import com.nhnacademy.common.world.staticForWorld.StaticObject;
import com.nhnacademy.common.world.staticForWorld.Target;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

public class CannonGameWorld extends PhysicsWorld {
    public enum GameMode {
        CLASSIC,
        TIME_ATTACK,
        LIMITED_SHOTS,
        PUZZLE
    }

    private Cannon cannon;
    private final List<Projectile> projectiles = new ArrayList<>();
    private final List<Target> targets = new ArrayList<>();
    private final List<StaticObject> obstacles = new ArrayList<>();
    private int score;
    private int shotsRemaining;
    private GameMode gameMode = GameMode.CLASSIC;
    private int currentLevel = 1;
    private boolean levelComplete;
    private boolean gameOver;
    private int width;
    private int height;

    private Label scoreLabel;
    private Label shotsLabel;
    private Label modeLabel;

    public CannonGameWorld() {
        this(0, 0);
    }

    public CannonGameWorld(int width, int height) {
        this.width = width;
        this.height = height;
        configureProjectilePhysics();
    }

    public Cannon getCannon() {
        return cannon;
    }

    public void loadLevel(Level level) {
        if (level == null) {
            throw new IllegalArgumentException("level must not be null");
        }
        this.currentLevel = level.getLevelNumber();
        this.gameMode = level.getGameMode();
        this.shotsRemaining = level.getShotsRemaining();
        this.cannon = level.getCannon();

        targets.clear();
        targets.addAll(level.getTargets());
        obstacles.clear();
        obstacles.addAll(level.getObstacles());
        projectiles.clear();

        updateUi();
    }

    public void addTarget(Target target) {
        if (target == null) {
            throw new IllegalArgumentException("target must not be null");
        }
        targets.add(target);
    }

    public Projectile fire() {
        if (cannon == null || shotsRemaining <= 0 || gameOver) {
            return null;
        }
        Projectile projectile = cannon.fire();
        projectiles.add(projectile);
        addObject(projectile);
        shotsRemaining--;
        updateUi();
        return projectile;
    }

    @Override
    public void update(double deltaTime) {
        super.update(deltaTime);
        handleProjectileCollisions();

        for (Projectile projectile : projectiles) {
            if (projectile.hasExploded()) {
                handleExplosion(projectile);
            }
        }

        removeDestroyed();
        score = calculateScore();
        updateUi();
        checkWinCondition();
    }

    public void render(RenderContext gc) {
        if (gc == null) {
            throw new IllegalArgumentException("graphicsContext must not be null");
        }
        if (cannon != null) {
            cannon.paint(gc);
        }
        for (StaticObject obstacle : obstacles) {
            obstacle.paint(gc);
        }
        for (Target target : targets) {
            target.paint(gc);
        }
        for (Projectile projectile : projectiles) {
            projectile.paint(gc);
        }
    }

    public void handleExplosion(Projectile projectile) {
        if (projectile == null) {
            return;
        }
        Point center = projectile.getCenter();
        double radius = projectile.getType().getExplosionRadius();

        for (Target target : targets) {
            if (target.isDestroyed()) {
                continue;
            }
            double dx = target.getBounds().getCenterX() - center.getX();
            double dy = target.getBounds().getCenterY() - center.getY();
            double distance = Math.sqrt((dx * dx) + (dy * dy));
            if (distance > radius) {
                continue;
            }
            double ratio = 1 - (distance / radius);
            double damage = ratio * 2.0;
            target.takeDamage(damage);
        }
    }

    public void checkWinCondition() {
        boolean allDestroyed = targets.stream().allMatch(Target::isDestroyed);
        switch (gameMode) {
            case CLASSIC -> {
                if (allDestroyed) {
                    levelComplete = true;
                }
            }
            case LIMITED_SHOTS -> {
                if (allDestroyed) {
                    levelComplete = true;
                } else if (shotsRemaining <= 0) {
                    gameOver = true;
                }
            }
            case TIME_ATTACK, PUZZLE -> {
                if (allDestroyed) {
                    levelComplete = true;
                }
            }
            default -> {
                // no-op
            }
        }
    }

    public VBox createUiPanel() {
        if (scoreLabel == null) {
            scoreLabel = new Label("Score: 0");
            shotsLabel = new Label("Shots: 0");
            modeLabel = new Label("Mode: CLASSIC");
        }
        HBox row = new HBox(10, scoreLabel, shotsLabel, modeLabel);
        VBox panel = new VBox(8, row);
        return panel;
    }

    public int getScore() {
        return score;
    }

    public int getShotsRemaining() {
        return shotsRemaining;
    }

    public GameMode getGameMode() {
        return gameMode;
    }

    public int getCurrentLevel() {
        return currentLevel;
    }

    public boolean isLevelComplete() {
        return levelComplete;
    }

    public boolean isGameOver() {
        return gameOver;
    }

    public List<Projectile> getProjectiles() {
        return new ArrayList<>(projectiles);
    }

    public List<Target> getTargets() {
        return new ArrayList<>(targets);
    }

    public List<StaticObject> getObstacles() {
        return new ArrayList<>(obstacles);
    }

    private void removeDestroyed() {
        projectiles.removeIf(Projectile::hasExploded);
        Iterator<Target> iterator = targets.iterator();
        while (iterator.hasNext()) {
            Target target = iterator.next();
            if (target.isDestroyed()) {
                iterator.remove();
            }
        }
    }

    private int calculateScore() {
        int total = score;
        for (Target target : targets) {
            if (target.isDestroyed()) {
                total += target.getPoints();
            }
        }
        return total;
    }

    private void updateUi() {
        if (scoreLabel == null) {
            return;
        }
        scoreLabel.setText("Score: " + score);
        shotsLabel.setText("Shots: " + shotsRemaining);
        modeLabel.setText("Mode: " + gameMode);
    }

    private void configureProjectilePhysics() {
        setSurfaceFrictionEnabled(false);
        setAirResistanceEnabled(false);
    }

    private void handleProjectileCollisions() {
        if (projectiles.isEmpty() || targets.isEmpty()) {
            return;
        }
        List<Projectile> newProjectiles = new ArrayList<>();
        for (Projectile projectile : new ArrayList<>(projectiles)) {
            if (projectile.hasExploded()) {
                continue;
            }
            for (Target target : targets) {
                if (target.isDestroyed()) {
                    continue;
                }
                if (projectile.collidesWith(target)) {
                    target.handleCollision(projectile);
                    projectile.handleCollision(target);
                    newProjectiles.addAll(projectile.getSpawnedProjectiles());
                    break;
                }
            }
        }
        for (Projectile spawned : newProjectiles) {
            projectiles.add(spawned);
            addObject(spawned);
        }
    }
}
