package com.nhnacademy.common;

import com.nhnacademy.common.render.DrawingContext;
import com.nhnacademy.common.world.entityForWorld.PaintableBall;
import com.nhnacademy.common.world.World;
import javafx.scene.paint.Color;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.mockito.ArgumentMatchers.anyDouble;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;

class WorldDrawTest {
    @Test
    void draw_executesWithoutException() {
        World world = new World(200, 150);
        world.add(new PaintableBall(50, 50, 10, Color.RED));
        DrawingContext gc = mock(DrawingContext.class);

        assertDoesNotThrow(() -> world.draw(gc));
    }

    @Test
    void draw_withEmptyWorld_executes() {
        World world = new World(200, 150);
        DrawingContext gc = mock(DrawingContext.class);

        assertDoesNotThrow(() -> world.draw(gc));

        // Verify background is cleared for the full world size
        verify(gc).clearRect(0, 0, 200, 150);
    }

    @Test
    void draw_withMultipleBalls_drawsAll() {
        World world = new World(200, 150);
        world.add(new PaintableBall(50, 50, 10, Color.RED));
        world.add(new PaintableBall(120, 80, 15, Color.BLUE));
        DrawingContext gc = mock(DrawingContext.class);

        world.draw(gc);

        verify(gc, times(2)).fillOval(anyDouble(), anyDouble(), anyDouble(), anyDouble());
        verify(gc, times(2)).strokeOval(anyDouble(), anyDouble(), anyDouble(), anyDouble());
    }
}
