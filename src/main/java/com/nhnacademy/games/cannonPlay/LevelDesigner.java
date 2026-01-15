package com.nhnacademy.games.cannonPlay;

import com.nhnacademy.common.world.Cannon;
import com.nhnacademy.common.world.CannonGameWorld;
import com.nhnacademy.common.world.Level;
import com.nhnacademy.common.world.staticForWorld.StaticObject;
import com.nhnacademy.common.world.staticForWorld.Target;
import com.nhnacademy.common.world.TargetType;
import com.nhnacademy.common.world.staticForWorld.UnbreakableBrick;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javafx.scene.paint.Color;

public class LevelDesigner {
    private final int width;
    private final int height;

    public LevelDesigner(int width, int height) {
        if (width <= 0 || height <= 0) {
            throw new IllegalArgumentException("width and height must be > 0");
        }
        this.width = width;
        this.height = height;
    }

    public Level createPyramidLevel(int levelNumber) {
        List<Target> targets = new ArrayList<>();
        double baseWidth = 60;
        double baseHeight = 40;
        int rows = 4;
        double startX = width - 320;
        double startY = height - 120;
        for (int row = 0; row < rows; row++) {
            int count = rows - row;
            double rowX = startX + (row * (baseWidth / 2.0));
            double rowY = startY - (row * baseHeight);
            for (int col = 0; col < count; col++) {
                double x = rowX + (col * baseWidth);
                targets.add(new Target(x, rowY, baseWidth, baseHeight, TargetType.WOODEN));
            }
        }
        return buildLevel(levelNumber, CannonGameWorld.GameMode.CLASSIC, 10, targets, List.of());
    }

    public Level createArchLevel(int levelNumber) {
        List<Target> targets = new ArrayList<>();
        double blockW = 50;
        double blockH = 30;
        double startX = width - 300;
        double groundY = height - 80;
        for (int i = 0; i < 5; i++) {
            targets.add(new Target(startX + (i * blockW), groundY, blockW, blockH, TargetType.STONE));
        }
        targets.add(new Target(startX, groundY - blockH, blockW, blockH, TargetType.STONE));
        targets.add(new Target(startX + (4 * blockW), groundY - blockH, blockW, blockH, TargetType.STONE));
        targets.add(new Target(startX + (2 * blockW), groundY - (2 * blockH), blockW, blockH,
                TargetType.GLASS));

        return buildLevel(levelNumber, CannonGameWorld.GameMode.CLASSIC, 8, targets, List.of());
    }

    public Level createTowerLevel(int levelNumber) {
        List<Target> targets = new ArrayList<>();
        double blockW = 50;
        double blockH = 30;
        double startX = width - 200;
        double startY = height - 100;
        for (int i = 0; i < 6; i++) {
            TargetType type = (i % 2 == 0) ? TargetType.METAL : TargetType.STONE;
            targets.add(new Target(startX, startY - (i * blockH), blockW, blockH, type));
        }
        return buildLevel(levelNumber, CannonGameWorld.GameMode.LIMITED_SHOTS, 6, targets, List.of());
    }

    public Level createDominoLevel(int levelNumber) {
        List<Target> targets = new ArrayList<>();
        double blockW = 40;
        double blockH = 60;
        double startX = width - 420;
        double startY = height - 120;
        for (int i = 0; i < 7; i++) {
            double x = startX + (i * (blockW + 10));
            targets.add(new Target(x, startY, blockW, blockH, TargetType.WOODEN));
        }
        targets.add(new Target(startX + 3 * (blockW + 10), startY - 70, blockW, blockH, TargetType.TNT));

        return buildLevel(levelNumber, CannonGameWorld.GameMode.CLASSIC, 4, targets, List.of());
    }

    public Level createPuzzleLevel(int levelNumber) {
        List<Target> targets = new ArrayList<>();
        List<StaticObject> obstacles = new ArrayList<>();
        double blockW = 50;
        double blockH = 35;
        double startX = width - 360;
        double startY = height - 100;

        obstacles.add(new UnbreakableBrick(startX + 40, startY - 80, 120, 20, Color.DARKGRAY));
        targets.add(new Target(startX, startY, blockW, blockH, TargetType.GLASS));
        targets.add(new Target(startX + 120, startY, blockW, blockH, TargetType.WOODEN));
        targets.add(new Target(startX + 60, startY - 40, blockW, blockH, TargetType.STONE));

        return buildLevel(levelNumber, CannonGameWorld.GameMode.PUZZLE, 5, targets, obstacles);
    }

    public void saveLevel(Level level, Path path) {
        if (level == null || path == null) {
            throw new IllegalArgumentException("level and path must not be null");
        }
        String json = toJson(level);
        try {
            Files.writeString(path, json);
        } catch (IOException e) {
            throw new IllegalStateException("failed to save level", e);
        }
    }

    public Level loadLevel(Path path) {
        if (path == null) {
            throw new IllegalArgumentException("path must not be null");
        }
        try {
            String json = Files.readString(path);
            return fromJson(json);
        } catch (IOException e) {
            throw new IllegalStateException("failed to load level", e);
        }
    }

    public boolean validateLevel(Level level) {
        if (level == null || level.getCannon() == null) {
            return false;
        }
        if (level.getTargets().isEmpty()) {
            return false;
        }
        return level.getTargets().stream().allMatch(target ->
                target.getBounds().getMinX() >= 0
                        && target.getBounds().getMaxX() <= width
                        && target.getBounds().getMinY() >= 0
                        && target.getBounds().getMaxY() <= height);
    }

    private Level buildLevel(int levelNumber,
                             CannonGameWorld.GameMode mode,
                             int shots,
                             List<Target> targets,
                             List<StaticObject> obstacles) {
        Cannon cannon = new Cannon(100, height - 80);
        return new Level(levelNumber, mode, shots, cannon, targets, obstacles);
    }

    private String toJson(Level level) {
        StringBuilder builder = new StringBuilder();
        builder.append("{\"levelNumber\":").append(level.getLevelNumber())
                .append(",\"mode\":\"").append(level.getGameMode()).append("\"")
                .append(",\"shots\":").append(level.getShotsRemaining())
                .append(",\"cannon\":{\"x\":").append(level.getCannon().getX())
                .append(",\"y\":").append(level.getCannon().getY()).append("}")
                .append(",\"targets\":[");

        List<Target> targets = level.getTargets();
        for (int i = 0; i < targets.size(); i++) {
            Target target = targets.get(i);
            builder.append("{\"x\":").append(target.getBounds().getMinX())
                    .append(",\"y\":").append(target.getBounds().getMinY())
                    .append(",\"w\":").append(target.getBounds().getWidth())
                    .append(",\"h\":").append(target.getBounds().getHeight())
                    .append(",\"type\":\"").append(target.getType()).append("\"}");
            if (i < targets.size() - 1) {
                builder.append(",");
            }
        }
        builder.append("],\"obstacles\":[");
        List<StaticObject> obstacles = level.getObstacles();
        for (int i = 0; i < obstacles.size(); i++) {
            StaticObject obstacle = obstacles.get(i);
            builder.append("{\"x\":").append(obstacle.getBounds().getMinX())
                    .append(",\"y\":").append(obstacle.getBounds().getMinY())
                    .append(",\"w\":").append(obstacle.getBounds().getWidth())
                    .append(",\"h\":").append(obstacle.getBounds().getHeight())
                    .append("}");
            if (i < obstacles.size() - 1) {
                builder.append(",");
            }
        }
        builder.append("]}");
        return builder.toString();
    }

    private Level fromJson(String json) {
        int levelNumber = (int) extractNumber(json, "\"levelNumber\":");
        String mode = extractString(json, "\"mode\":\"", "\"");
        int shots = (int) extractNumber(json, "\"shots\":");
        double cannonX = extractNumber(json, "\"cannon\":{\"x\":");
        double cannonY = extractNumber(json, "\"y\":");
        Cannon cannon = new Cannon(cannonX, cannonY);

        List<Target> targets = parseTargets(json);
        List<StaticObject> obstacles = parseObstacles(json);
        CannonGameWorld.GameMode gameMode = CannonGameWorld.GameMode.valueOf(mode);
        return new Level(levelNumber, gameMode, shots, cannon, targets, obstacles);
    }

    private List<Target> parseTargets(String json) {
        List<Target> targets = new ArrayList<>();
        Pattern pattern = Pattern.compile("\\{\"x\":(.*?),\"y\":(.*?),\"w\":(.*?),\"h\":(.*?),\"type\":\"(.*?)\"\\}");
        Matcher matcher = pattern.matcher(json);
        while (matcher.find()) {
            double x = Double.parseDouble(matcher.group(1));
            double y = Double.parseDouble(matcher.group(2));
            double w = Double.parseDouble(matcher.group(3));
            double h = Double.parseDouble(matcher.group(4));
            TargetType type = TargetType.valueOf(matcher.group(5));
            targets.add(new Target(x, y, w, h, type));
        }
        return targets;
    }

    private List<StaticObject> parseObstacles(String json) {
        List<StaticObject> obstacles = new ArrayList<>();
        Pattern pattern = Pattern.compile("\\{\"x\":(.*?),\"y\":(.*?),\"w\":(.*?),\"h\":(.*?)\\}");
        Matcher matcher = pattern.matcher(json);
        while (matcher.find()) {
            double x = Double.parseDouble(matcher.group(1));
            double y = Double.parseDouble(matcher.group(2));
            double w = Double.parseDouble(matcher.group(3));
            double h = Double.parseDouble(matcher.group(4));
            obstacles.add(new UnbreakableBrick(x, y, w, h, Color.DARKGRAY));
        }
        return obstacles;
    }

    private double extractNumber(String json, String prefix) {
        int start = json.indexOf(prefix);
        if (start < 0) {
            throw new IllegalArgumentException("missing field: " + prefix);
        }
        start += prefix.length();
        int end = start;
        while (end < json.length() && "0123456789.-".indexOf(json.charAt(end)) >= 0) {
            end++;
        }
        return Double.parseDouble(json.substring(start, end));
    }

    private String extractString(String json, String prefix, String suffix) {
        int start = json.indexOf(prefix);
        if (start < 0) {
            throw new IllegalArgumentException("missing field: " + prefix);
        }
        start += prefix.length();
        int end = json.indexOf(suffix, start);
        if (end < 0) {
            throw new IllegalArgumentException("missing terminator for: " + prefix);
        }
        return json.substring(start, end).toUpperCase(Locale.ROOT);
    }
}
