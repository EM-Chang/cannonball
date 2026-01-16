package com.nhnacademy.games.breakout.studyLab;

import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Leaderboard {
    private static final String FILE = "highscores.txt";

    private List<ScoreEntry> scores = new ArrayList<>();

    public void addScore(String name, int score) {
        if (name == null || name.isEmpty()) {
            throw new IllegalArgumentException("name must not be null or empty");
        }
        scores.add(new ScoreEntry(name, score, LocalDateTime.now()));
        scores.sort((a, b) -> Integer.compare(b.score, a.score));
        if (scores.size() > 10) {
            scores = new ArrayList<>(scores.subList(0, 10));
        }
        save();
    }

    public List<ScoreEntry> getTopScores() {
        return Collections.unmodifiableList(scores);
    }

    private void save() {
        Path path = Paths.get(FILE);
        try (BufferedWriter writer = Files.newBufferedWriter(path)) {
            for (ScoreEntry entry : scores) {
                writer.write(entry.name + "," + entry.score + "," + entry.timestamp);
                writer.newLine();
            }
        } catch (IOException e) {
            throw new IllegalStateException("failed to save leaderboard", e);
        }
    }

    public static class ScoreEntry {
        private final String name;
        private final int score;
        private final LocalDateTime timestamp;

        public ScoreEntry(String name, int score, LocalDateTime timestamp) {
            this.name = name;
            this.score = score;
            this.timestamp = timestamp;
        }

        public String getName() {
            return name;
        }

        public int getScore() {
            return score;
        }

        public LocalDateTime getTimestamp() {
            return timestamp;
        }
    }
}
