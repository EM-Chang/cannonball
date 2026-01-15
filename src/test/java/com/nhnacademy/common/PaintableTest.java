package com.nhnacademy.common;

import com.nhnacademy.common.behaviorcontracts.CollisionAction;
import com.nhnacademy.common.behaviorcontracts.Paintable;
import com.nhnacademy.common.geometry.Point;
import com.nhnacademy.common.world.entityForWorld.Ball;
import com.nhnacademy.common.world.entityForWorld.Box;
import java.util.ArrayList;
import java.util.List;
import javafx.scene.paint.Color;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class PaintableTest {

    @Test
    void ball_implementsPaintable() {
        Ball ball = new Ball(new Point(0, 0), 5);

        assertTrue(ball instanceof Paintable);
    }

    @Test
    void box_implementsPaintable() {
        Box box = new Box(new Point(0, 0), 10, 20, Color.RED, CollisionAction.BOUNCE);

        assertTrue(box instanceof Paintable);
    }

    @Test
    void polymorphism_handlesPaintableList() {
        List<Paintable> paintables = new ArrayList<>();
        paintables.add(new Ball(new Point(0, 0), 5));
        paintables.add(new Box(new Point(0, 0), 10, 20, Color.BLUE, CollisionAction.STOP));

        assertEquals(2, paintables.size());
    }
}
