# Demo Detail
## Directory: src/main/java/com/nhnacademy/Demos/SmallDemo

- AddRandomBallDemo.java: Random balls in a world; click to add a ball if it fits.
- CollisionVisualDemo.java: Visualize simple collision checks between static balls.
- ExternalEffectSandbox.java: Sandbox for PhysicsWorld; tweak forces and spawn objects.
- PaintableBallDrawDemo.java: Draw a few colored balls on a canvas.
- SingleBallDemo.java: Show one red ball on a canvas.
- WorldDrawDemo.java: Draw a World with multiple paintable balls.

Call tree (between items):
```
AddRandomBallDemo.java: Calls world setup, add, and draw routines for random balls.
CollisionVisualDemo.java: Calls draw and collision checks for static balls.
ExternalEffectSandbox.java: Calls PhysicsWorld update and renders physics objects.
PaintableBallDrawDemo.java: Calls PaintableBall.draw for a few colored balls.
SingleBallDemo.java: Calls GraphicsContext.fillOval to render one ball.
WorldDrawDemo.java: Calls World.add and World.draw for multiple balls.
```

## Directory: src/main/java/com/nhnacademy/Demos/SimpleWorldMVP

Call tree (between items):
```
SimpleWorldApp.java: Creates a SimpleWorld and starts the GameLoop.
└─ GameLoop.java: Calls world.update and renders each frame.
```

## Directory: src/main/java/com/nhnacademy/Demos/MovableWorldMVP

Call tree (between items):
```
MovableWorldApp.java: Calls spawner setup and starts the game loop with trails.
├─ PhysicsEngine.java: For field.
├─ BallSpawner.java: Calls world.add and initial TrailVisualizer.addRecord.
│  └─ TrailVisualizer.java: Called to record trails during spawn.
├─ GameLoop.java: Calls physics update, draw, and FPS updates.
│  ├─ PhysicsEngine.java: Called to apply gravity, friction, and movement.
│  │  └─ TrailVisualizer.java: Called to add trails during physics update.
│  └─ TrailVisualizer.java: Called to record/prune/draw trails each frame.
└─ TrailVisualizer.java: For field.
```

## Directory: src/main/java/com/nhnacademy/Demos/BoundedWorldMVP

Call tree (between items):
```
BasicBoundedWorldApp.java: Calls GameLoop to update world and render.
└─ GameLoop.java: Calls callbacks and world.update per frame.

AdvancedCollisionApp.java: Calls GameLoop to update world and render with gravity.
└─ GameLoop.java: Calls callbacks and world.update per frame.
```
