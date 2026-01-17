# Ball and the Subclasses

## Goal
Understand how Ball and its subclasses work together and how they add behavior through inheritance and interfaces.

## Prerequisites
- Java class inheritance and method overriding
- Basic vector math (position, velocity)
- Familiarity with the project packages

## Learning Steps
1. Identify Ball's core state (position, radius, color) and core behaviors (paint, bounds).
2. List each subclass and what it adds (movement, collision, physics, effects).
3. Trace how a Ball is updated in the game loop (move, collision, render).
4. Compare subclasses by reading their constructors and overridden methods.
5. Modify one subclass behavior and verify the change in a demo or test.

## Practice Tasks
- Trace a Ball's position update from input to render in `CannonGame`.
- Compare `Ball` and `MovableBall`, then explain which class owns velocity.
- Find one subclass that overrides collision handling and describe its rule.

## Checkpoints
- I can explain the responsibility split between `Ball` and its subclasses.
- I can identify which class owns movement and which owns collision.
- I can add a small behavior to a subclass without breaking the base class.

## Notes
- Keep base class behavior minimal and push variations into subclasses.
- Prefer delegation to shared helpers when behavior is repeated.

---

# StaticObject and the Subclasses

## Goal
Understand StaticObject as a base for non-moving world objects and how its subclasses model obstacles and targets.

## Prerequisites
- Java class inheritance and method overriding
- Familiarity with `StaticObject`, bricks, and targets in cannonPlay

## Learning Steps
1. Identify StaticObject's core state (position, size, color) and how it validates inputs.
2. List each subclass and what it adds (breakable state, hit points, special effects).
3. Trace how static objects are used in `LevelDesigner` and `CannonGameWorld`.
4. Compare rendering differences between bricks and targets.
5. Modify one subclass behavior and verify the change in a demo or test.

## Practice Tasks
- Trace how a `StaticObject` becomes part of a Level and is rendered.
- Compare `SimpleBrick` and `MultiHitBrick` and explain their hit logic.
- Find one subclass with special effects and describe how it triggers.

## Checkpoints
- I can explain what belongs in StaticObject vs subclasses.
- I can identify which classes control durability and scoring.
- I can add a new static subclass without changing existing ones.

## Notes
- Keep shared geometry and color in the base class.
- Push gameplay rules (hits, explosions, drops) into subclasses.


# Bounds and the Subclasses

## Goal
Understand how Bounds defines a common collision API and how concrete bounds implement shape-specific logic.

## Prerequisites
- Abstract classes and method overriding
- Coordinate systems (min/max, width/height)
- Basic collision concepts (overlap, containment)

## Learning Steps
1. Read the `Bounds` API and list the required methods (min/max).
2. Inspect `CircleBounds` and `RectangleBounds` to see how they store geometry.
3. Trace how `intersects` and `contains` use the abstract API.
4. Find where bounds are created (e.g., in Ball or Box) and used in collision checks.
5. Compare rectangle-rectangle vs circle-rectangle collisions in the codebase.

## Practice Tasks
- Draw the min/max box for a circle and verify `getWidth()`/`getHeight()`.
- Add a small test that checks `contains` for a boundary edge case.
- Explain why `Bounds` has no fields and how subclasses supply data.

## Checkpoints
- I can explain why `Bounds` is abstract and field-free.
- I can implement a new Bounds shape that fits the API.
- I can trace a collision check from object -> bounds -> intersects.

## Notes
- Bounds are “hitboxes,” not render shapes.
- Consistent min/max logic keeps collision code reusable.

# Point (immutable)

## Goal
Understand why `Point` is immutable and how that affects movement and state changes in the game.

## Prerequisites
- Basic class usage in Java
- Understanding of object references
- Familiarity with position updates in the game loop

## Learning Steps
1. Read `Point` and identify which fields are final and which methods return new values.
2. Find where positions are updated (e.g., `moveBy`, `moveTo`) and see how new Points are created.
3. Compare immutable Point usage with a hypothetical mutable version.
4. Trace a movement path and confirm no shared Point references are mutated.
5. Explain how immutability reduces side effects in collision and rendering.

## Practice Tasks
- Replace a position update with a new `Point` and confirm behavior is unchanged.
- Add a test that verifies the original `Point` reference does not change after a move.
- Trace where a Point is reused and confirm it is safe to share.

## Checkpoints
- I can explain why immutability makes position changes explicit.
- I can update positions without mutating shared objects.
- I can spot bugs that would arise with a mutable Point.

## Notes
- Immutability favors clarity over in-place updates.
- New objects are cheap compared to debugging hidden side effects.

---

# Nested static class WallCollision

## Goal
Understand why `WallCollision` is a nested static class and how it encapsulates collision results.

## Prerequisites
- Nested classes in Java
- Difference between static and non-static inner classes
- Basic collision concepts (wall, penetration)

## Learning Steps
1. Read `ToWallCollision.WallCollision` and list its fields.
2. Identify where it is created and why it carries both wall and penetration.
3. Compare static vs non-static inner class behavior (outer instance reference).
4. Trace how `WallCollision` flows into `resolveWallCollision`.
5. Consider alternatives (record, pair) and compare clarity.

## Practice Tasks
- Add a small helper method that creates a `WallCollision` for testing.
- Log the wall and penetration to confirm the collision path.
- Refactor `WallCollision` into a record and compare call sites.

## Checkpoints
- I can explain why `WallCollision` is static.
- I can describe what data it holds and why.
- I can trace how it drives wall response behavior.

## Notes
- Nested static classes avoid outer-instance coupling.
- Keep collision results small and explicit.

## Usage Example (static vs non-static)
Static nested class: which can not access non-static members.

Good for logically owned type without coupling with owner(outer)'s instance

`ToWallCollision.WallCollision hit = new ToWallCollision.WallCollision(Wall.LEFT, 2.0);`

Non-static inner class (requires outer instance):

`ToWallCollision outer = new ToWallCollision();`

`ToWallCollision.WallCollision hit = outer.new WallCollision(Wall.LEFT, 2.0);`

## Refactor to public record, nested.
Use a record for concise, immutable collision data.

Example:

`public record WallCollision(Wall wall, double penetration) { }`

Note: inside a class, nested records are implicitly `static`, so `public record` is enough.

# Subscribing to events
Event subscription (or event handler registration) is the act of attaching a callback to a UI component so it is notified when an event occurs.  

In JavaFX, methods like `setOnMouseMoved(...)` or `setOnKeyPressed(...)` register a handler; when the event fires, JavaFX invokes that handler.  
Benefits: decouples input logic from rendering, and keeps the response localized to the component that owns the event.

canvas.setOnMouseMoved(e -> this.handleMouseMove(e));
canvas.setOnMouseMoved(this::handleMouseMove);
