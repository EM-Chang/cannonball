package com.nhnacademy.common;

import com.nhnacademy.common.behaviorcontracts.worldcontracts.Collidable;
import com.nhnacademy.common.behaviorcontracts.worldcontracts.Collidable.CollisionAction;
import com.nhnacademy.common.behaviorcontracts.worldcontracts.Movable;
import com.nhnacademy.common.behaviorcontracts.worldcontracts.Paintable;
import com.nhnacademy.common.geometry.Bounds;
import com.nhnacademy.common.geometry.Point;
import com.nhnacademy.common.geometry.RectangleBounds;
import com.nhnacademy.common.geometry.Vector2D;
import com.nhnacademy.common.behaviorcontracts.gamecontracts.RenderContext;
import com.nhnacademy.common.world.Balls.Box;
import com.nhnacademy.Demos.SimpleWorldMVP.SimpleWorld;
import javafx.scene.paint.Color;
import java.util.List;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;

class SimpleWorldTest {

    @Test
    void worldConstruction_createsBoundariesForSize() {
        SimpleWorld world = new SimpleWorld(100, 80);
        List<Box> boundaries = world.getBoundaries();

        assertEquals(4, boundaries.size());
        double thickness = 20;

        Box top = boundaries.get(0);
        assertEquals(-thickness, top.getPosition().getX(), 0.0001);
        assertEquals(-thickness, top.getPosition().getY(), 0.0001);
        assertEquals(100 + (2 * thickness), top.getWidth(), 0.0001);
        assertEquals(thickness, top.getHeight(), 0.0001);

        Box bottom = boundaries.get(1);
        assertEquals(-thickness, bottom.getPosition().getX(), 0.0001);
        assertEquals(80, bottom.getPosition().getY(), 0.0001);
        assertEquals(100 + (2 * thickness), bottom.getWidth(), 0.0001);
        assertEquals(thickness, bottom.getHeight(), 0.0001);

        Box left = boundaries.get(2);
        assertEquals(-thickness, left.getPosition().getX(), 0.0001);
        assertEquals(0, left.getPosition().getY(), 0.0001);
        assertEquals(thickness, left.getWidth(), 0.0001);
        assertEquals(80, left.getHeight(), 0.0001);

        Box right = boundaries.get(3);
        assertEquals(100, right.getPosition().getX(), 0.0001);
        assertEquals(0, right.getPosition().getY(), 0.0001);
        assertEquals(thickness, right.getWidth(), 0.0001);
        assertEquals(80, right.getHeight(), 0.0001);
    }

    @Test
    void addObject_acceptsDifferentTypes() {
        SimpleWorld world = new SimpleWorld(100, 80);
        Object plain = new Object();
        Box box = new Box(new Point(10, 10), 5, 5, Color.RED, CollisionAction.BOUNCE);

        world.addObject(plain);
        world.addObject(box);

        List<Object> objects = world.getGameObjects();
        assertEquals(2, objects.size());
        assertTrue(objects.contains(plain));
        assertTrue(objects.contains(box));
    }

    @Test
    void update_movesOnlyMovableObjects() {
        SimpleWorld world = new SimpleWorld(100, 80);
        MovableStub movable = new MovableStub(new Point(0, 0), new Vector2D(1, 0));
        Object nonMovable = new Object();

        world.addObject(movable);
        world.addObject(nonMovable);

        world.update(1.0);

        assertEquals(1, movable.getMoveCalls());
        assertEquals(1, movable.getPosition().getX(), 0.0001);
        assertEquals(0, movable.getPosition().getY(), 0.0001);
    }

    @Test
    void render_paintsOnlyPaintableObjects() {
        SimpleWorld world = new SimpleWorld(100, 80);
        PaintableStub paintable = new PaintableStub();
        Object nonPaintable = new Object();
        RenderContext gc = mock(RenderContext.class);

        world.addObject(paintable);
        world.addObject(nonPaintable);

        world.render(gc);

        verify(gc, times(1)).fillOval(1, 2, 3, 4);
        verify(gc, times(1)).fillRect(0, 0, 100, 80);
    }

    @Test
    void update_handlesCollisionsBetweenCollidables() {
        SimpleWorld world = new SimpleWorld(100, 80);
        CollidableStub a = new CollidableStub(new RectangleBounds(40, 40, 10, 10));
        CollidableStub b = new CollidableStub(new RectangleBounds(45, 45, 10, 10));

        world.addObject(a);
        world.addObject(b);

        world.update(0.0);

        assertEquals(1, a.getCollisionCount());
        assertEquals(1, b.getCollisionCount());
    }

    private static class MovableStub implements Movable {
        private Point position;
        private final Vector2D velocity;
        private int moveCalls;

        private MovableStub(Point position, Vector2D velocity) {
            this.position = position;
            this.velocity = velocity;
        }

        @Override
        public void move(double deltaTime) {
            position = new Point(position.getX() + (velocity.getX() * deltaTime),
                    position.getY() + (velocity.getY() * deltaTime));
            moveCalls++;
        }

        @Override
        public Vector2D getVelocity() {
            return velocity;
        }

        @Override
        public void setVelocity(Vector2D velocity) {
            throw new UnsupportedOperationException("not needed for test");
        }

        public Point getPosition() {
            return position;
        }

        public int getMoveCalls() {
            return moveCalls;
        }
    }

    private static class PaintableStub implements Paintable {
        @Override
        public void paint(RenderContext gc) {
            gc.fillOval(1, 2, 3, 4);
        }
    }

    private static class CollidableStub implements Collidable {
        private final Bounds bounds;
        private int collisionCount;
        private CollisionAction collisionAction = CollisionAction.BOUNCE;

        private CollidableStub(Bounds bounds) {
            this.bounds = bounds;
        }

        @Override
        public Bounds getBounds() {
            return bounds;
        }

        @Override
        public void handleCollision(Collidable other) {
            collisionCount++;
        }

        @Override
        public CollisionAction getCollisionAction() {
            return collisionAction;
        }

        @Override
        public void setCollisionAction(CollisionAction action) {
            collisionAction = action;
        }

        public int getCollisionCount() {
            return collisionCount;
        }
    }
}
