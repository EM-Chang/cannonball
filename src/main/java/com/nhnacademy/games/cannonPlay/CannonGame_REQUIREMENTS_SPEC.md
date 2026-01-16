# Cannon Game Project - Functional Requirements Specification

## 1. Project Overview

### 1.1 Purpose
Build a physics-based cannon game in JavaFX to practice object-oriented design, game loops, and input handling.

### 1.2 Scope (cannonPlay)
Main application: `CannonGame`.
Extended application: `CannonGameWithPane` (right-side controls for external effects and level selection).
Core game model: `CannonGameWorld` with Levels and Targets.
External effects: Gravity, Wind, Air Resistance, Surface Friction, Material restitution.
Collision handling: internal physics utilities (`ToWallCollision`, `ToBallCollision`) and restitution.

---

## 2. Core Game Objects

### 2.1 Cannon
Attributes: Position, firing angle, firing power (100-1000).
Barrel: Length, width.
Charge: Start/stop charge, query charge level.
Max charge time: 2 seconds.
Fire: Create and launch projectiles.
Angle limit: -90 deg to 0 deg (fire upward only).

### 2.2 Projectile
Base radius: 8 pixels.
Trajectory: Store up to 100 points.
Explosion: Explosion handling when required by type.

### 2.3 Projectile Types
Normal: Black, 1.0x mass, 50 explosion radius, basic.
Heavy: Gray, 2.0x mass, 70 explosion radius, high penetration.
Explosive: Red, 1.0x mass, 100 explosion radius, explosion damage.
Scatter: Blue, 0.8x mass, 30 explosion radius, splits into 5.
Bouncy: Green, 1.0x mass, 40 explosion radius, increased bounce.

### 2.4 Target
Attributes: Position, size, HP, score, type.
Damage indicator: Show crack graphics when HP <= 50 percent.
Destruction effect: Mark as destroyed and update score.

### 2.5 Target Types
Wood: 50 points, brown, durability 1.0.
Stone: 100 points, gray, durability 2.0.
Metal: 200 points, silver, durability 3.0.
Glass: 75 points, sky blue, durability 0.5.
TNT: 300 points, red, durability 1.0 (chain explosion).

---

## 3. Physics and External Effects

### 3.1 Gravity
Effect: Pulls objects downward.
Default: 500 pixels/s^2.
Application: Applied continuously to physical objects.

### 3.2 Wind
Effect: Influences objects in a direction.
Variation: Natural variation (noise applied).
Controls: Angle (deg) and Strength (pixels/s).

### 3.3 Air Resistance
Effect: Drag force opposing velocity.
Controls: Drag coefficient slider (0-5).

### 3.4 Surface Friction
Static: Coefficient 0.5 (default).
Kinetic: Coefficient 0.3 (default).
Condition: Applied when in contact with the ground.
Units: Unitless.

### 3.5 Restitution (Coefficient of Restitution)
Rubber: 0.9.
Steel: 0.8.
Wood: 0.6.
Glass: 0.7.
Clay: 0.2.
Superball: 0.95.

---

## 4. Levels and Game World

### 4.1 Level
Content: Targets, obstacles, and game mode.
Load: Levels can be loaded or replaced at runtime.

### 4.2 CannonGameWorld
Responsibilities: Maintain cannon, projectiles, targets, and score.
Game loop: Update objects, handle collisions (internalPhysics), resolve explosions.
UI: Provide a top panel showing score/status.

---

## 5. Game Modes (CannonGameWorld.GameMode)

Classic: Destroy all targets; loss if targets remain after ammo is gone.
Time Limit: Destroy all targets within 60 seconds; loss on time out.
Limited Shots: Destroy all targets with 10 shots; loss when out of ammo.
Puzzle: Destroy in a specific order; loss on wrong order.

---

## 6. UI and Controls (cannonPlay)

### 6.1 CannonGame (Main UI)
Main menu includes Start Game, Level Select, Settings, Exit.
Game scene uses a Canvas for rendering, a top UI panel from `CannonGameWorld`, and a bottom control panel (mode selection, power slider, angle label, status).
Input uses mouse press/release to charge and fire, mouse move to update cannon angle, and keyboard controls for pause and adjustments.

### 6.2 CannonGameWithPane (Extended UI)
Split view: game canvas on the left, control pane on the right.
Right pane uses tabs: Effects (Gravity, Wind angle/strength, Air Resistance, Surface Friction, Material) and Levels (LevelDesigner buttons and Default level).

---

## 7. Out of Scope for cannonPlay
Brick breaker features are implemented in separate packages but are not part of cannonPlay requirements.
