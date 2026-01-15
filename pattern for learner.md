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
