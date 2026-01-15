package com.nhnacademy.games.breakout;

import com.nhnacademy.common.world.staticForWorld.MultiHitBrick;
import com.nhnacademy.common.world.staticForWorld.SimpleBrick;
import javafx.scene.paint.Color;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class BrickTest {

    @Test
    void testSimpleBrickDestruction() {
        SimpleBrick brick = new SimpleBrick(100, 100, 70, 20, Color.BLUE, 10);

        assertFalse(brick.isBroken());
        brick.hit(1);
        assertTrue(brick.isBroken());
        assertEquals(10, brick.getPoints());
    }

    @Test
    void testMultiHitBrick() {
        MultiHitBrick brick = new MultiHitBrick(100, 100, 70, 20, Color.RED, 30, 3);

        assertEquals(3, brick.getHitPoints());
        assertFalse(brick.isBroken());

        brick.hit(1);
        assertEquals(2, brick.getHitPoints());
        assertFalse(brick.isBroken());

        brick.hit(1);
        brick.hit(1);
        assertTrue(brick.isBroken());
        assertEquals(30, brick.getPoints());
    }
}
