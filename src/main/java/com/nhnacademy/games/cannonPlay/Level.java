package com.nhnacademy.games.cannonPlay;

import com.nhnacademy.common.world.staticForWorld.StaticObject;
import com.nhnacademy.common.world.staticForWorld.Target;

import java.util.ArrayList;
import java.util.List;

public class Level {
    private final int levelNumber;
    private final CannonGameWorld.GameMode gameMode;
    private final int shotsRemaining;
    private final Cannon cannon;
    private final List<Target> targets;
    private final List<StaticObject> obstacles;

    public Level(int levelNumber,
                 CannonGameWorld.GameMode gameMode,
                 int shotsRemaining,
                 Cannon cannon,
                 List<Target> targets,
                 List<StaticObject> obstacles) {
        if (levelNumber <= 0) {
            throw new IllegalArgumentException("levelNumber must be > 0");
        }
        if (gameMode == null) {
            throw new IllegalArgumentException("gameMode must not be null");
        }
        if (cannon == null) {
            throw new IllegalArgumentException("cannon must not be null");
        }
        this.levelNumber = levelNumber;
        this.gameMode = gameMode;
        this.shotsRemaining = shotsRemaining;
        this.cannon = cannon;
        this.targets = new ArrayList<>(targets == null ? List.of() : targets);
        this.obstacles = new ArrayList<>(obstacles == null ? List.of() : obstacles);
    }

    public int getLevelNumber() {
        return levelNumber;
    }

    public CannonGameWorld.GameMode getGameMode() {
        return gameMode;
    }

    public int getShotsRemaining() {
        return shotsRemaining;
    }

    public Cannon getCannon() {
        return cannon;
    }

    public List<Target> getTargets() {
        return new ArrayList<>(targets);
    }

    public List<StaticObject> getObstacles() {
        return new ArrayList<>(obstacles);
    }
}
