# Cannon Game Project - Functional Requirements Specification

## 1. Project Overview

### 1.1 Purpose
Learn the core concepts of object-oriented programming and gain practical game development experience by building a physics-based cannon game.

### 1.2 Scope
- A step-by-step learning course consisting of 10 chapters
- Final deliverables: a complete cannon game and a brick breaker game
- Two games implemented using shared game objects

---

## 2. Core Game Objects

### 2.1 Ball
| Item | Requirement |
|------|-------------|
| **Attributes** | Center position, radius, color |
| **Constraint** | Radius must be positive |
| **Error Handling** | Throw errors for invalid input |

### 2.2 MovableBall
| Item | Requirement |
|------|-------------|
| **Attributes** | Velocity vector (horizontal, vertical) |
| **Behavior** | Moves over time |
| **Movement Formula** | New position = current position + velocity × time |

### 2.3 BoundedBall
| Item | Requirement |
|------|-------------|
| **Function** | Detect and reflect boundary collisions |
| **Reflection** | Reverse velocity direction on wall collision |
| **Boundary Check** | Check all four boundaries (top/bottom/left/right) |
| **move(...)** | Move by velocity, keep outline within bounds (center adjusted by radius), reflect velocity on collisions |
| **createBalls(...)** | Create multiple bounded balls within world bounds (valid size, non-overlapping optional) |

### 2.4 Box
| Item | Requirement |
|------|-------------|
| **Attributes** | Position, width, height, color |
| **Use** | Used as boundaries, obstacles, or targets |

### 2.5 MovableBox
| Item | Requirement |
|------|-------------|
| **Attributes** | Velocity vector (horizontal, vertical) |
| **Behavior** | Moves over time |
| **Use** | Moving obstacles, moving targets, paddle |

### 2.6 BoundedBox
| Item | Requirement |
|------|-------------|
| **Function** | Detect and reflect boundary collisions |
| **Reflection** | Reverse velocity direction on wall collision |
| **Use** | Auto-moving obstacles, back-and-forth targets |

---

## 3. Physics System

### 3.1 Gravity
| Item | Requirement |
|------|-------------|
| **Effect** | Pulls objects downward |
| **Default** | 500 pixels/s² (game coordinate system) |
| **Application** | Applied continuously to physical objects |

### 3.2 Wind
| Item | Requirement |
|------|-------------|
| **Effect** | Influences objects horizontally |
| **Variation** | Natural variation (noise applied) |
| **Direction** | Variable and adjustable |

### 3.3 Friction
| Item | Requirement |
|------|-------------|
| **Static Friction** | Coefficient 0.5 (default) |
| **Kinetic Friction** | Coefficient 0.3 (default) |
| **Condition** | Applied only when in contact with the ground |

### 3.4 Restitution (Coefficient of Restitution)
| Material | Restitution |
|----------|-------------|
| Rubber | 0.9 |
| Steel | 0.8 |
| Wood | 0.6 |
| Glass | 0.7 |
| Clay | 0.2 |
| Superball | 0.95 |

---

## 4. Cannon System

### 4.1 Cannon
| Item | Requirement |
|------|-------------|
| **Attributes** | Position, firing angle, firing power (100~1000) |
| **Barrel** | Length, width |
| **Charge** | Start/stop charge, query charge level |
| **Max Charge Time** | 2 seconds |
| **Fire** | Create and launch projectiles |
| **Angle Limit** | -90° ~ 0° (fire upward only) |

### 4.2 Projectile
| Item | Requirement |
|------|-------------|
| **Base Radius** | 8 pixels |
| **Trajectory** | Store up to 100 points |
| **Explosion** | Explosion handling |

### 4.3 Projectile Types
| Type | Color | Mass Multiplier | Explosion Radius | Special Ability |
|------|-------|-----------------|------------------|-----------------|
| Normal | Black | 1.0x | 50 | Basic |
| Heavy | Gray | 2.0x | 70 | High penetration |
| Explosive | Red | 1.0x | 100 | Explosion damage |
| Split | Blue | 0.8x | 30 | Splits into 5 |
| Bouncy | Green | 1.0x | 40 | Increased bounce |

---

## 5. Target System

### 5.1 Target
| Item | Requirement |
|------|-------------|
| **Attributes** | Position, size, HP, score, type |
| **Damage Indicator** | Show crack graphics when HP <= 50% |
| **Destruction Effect** | Opacity reduction animation |

### 5.2 Target Types
| Type | Score | Color | Durability |
|------|-------|-------|-----------|
| Wood | 50 | Brown | 1.0 |
| Stone | 100 | Gray | 2.0 |
| Metal | 200 | Silver | 3.0 |
| Glass | 75 | Sky Blue | 0.5 |
| TNT | 300 | Red | 1.0 (chain explosion) |

---

## 6. Game Modes

### 6.1 Game Mode Functions
- Update game state
- Check whether firing is allowed
- Check win/loss conditions
- Provide mode name and description

### 6.2 Game Mode Types
| Mode | Win Condition | Loss Condition |
|------|---------------|----------------|
| Classic | Destroy all targets | Targets remain after ammo is gone |
| Time Limit | Destroy all targets within 60 seconds | Time out |
| Limited Shots | Destroy all targets with 10 shots | Out of ammo |
| Puzzle | Destroy in a specific order | Wrong order |

---

## 7. Brick Breaker Game System

### 7.1 Paddle
| Item | Requirement |
|------|-------------|
| **Attributes** | Position, width, height, color |
| **Movement** | Horizontal only |
| **Boundary** | Stay within left/right bounds |
| **Control** | Keyboard or mouse |

### 7.2 Brick
| Item | Requirement |
|------|-------------|
| **Attributes** | Position, size, color, durability, score |
| **Destroy** | Durability decreases on ball collision |
| **Effect** | Visual effect and score gain on destruction |

### 7.3 Brick Types
| Type | Color | Durability | Score | Feature |
|------|-------|------------|-------|---------|
| Normal | Blue | 1 | 10 | Basic |
| Reinforced | Green | 2 | 20 | Requires 2 hits |
| Steel | Gray | 3 | 30 | Requires 3 hits |
| Gold | Gold | 1 | 50 | High score |
| Unbreakable | Black | ∞ | 0 | Indestructible |
| Moving | Purple | 1 | 40 | Moves horizontally |

### 7.4 PowerUp
| Type | Color | Effect |
|------|-------|--------|
| Paddle Expand | Green | Paddle width ×1.5 |
| Paddle Shrink | Red | Paddle width ×0.7 |
| Ball Speed Up | Orange | Ball speed ×1.3 |
| Ball Speed Down | Sky Blue | Ball speed ×0.8 |
| Multiball | Yellow | Add 2 balls |
| Piercing | Purple | Pierce bricks (5 seconds) |
| Extra Life | Pink | Life +1 |

### 7.5 Brick Breaker Rules
| Item | Requirement |
|------|-------------|
| **Start** | Ball waits on paddle before launch |
| **Launch** | Launch with spacebar or mouse click |
| **Life Loss** | Lose 1 life if the ball falls below the screen |
| **Clear** | Clear when all breakable bricks are destroyed |
| **Game Over** | Game over when lives reach 0 |

---

## 8. World System

### 8.1 Basic World
| Item | Requirement |
|------|-------------|
| **Attributes** | Width, height, object list, boundaries |
| **Boundaries** | Four walls define the bounds |
| **Update** | Move objects and check collisions |
| **Render** | Draw only drawable objects |

### 8.2 Physics World
| Item | Requirement |
|------|-------------|
| **Physics Engine** | Integrate a physics engine |
| **Global Forces** | Manage gravity, wind, and friction |
| **Collision Resolution** | Elastic collision handling |

### 8.3 Cannon Game World
| Item | Requirement |
|------|-------------|
| **Components** | Cannon, projectiles, targets, obstacles |
| **State** | Score, remaining shots, current level |
| **Functions** | Load levels, fire, handle explosions, check win condition |

### 8.4 Brick Breaker World
| Item | Requirement |
|------|-------------|
| **Components** | Paddle, balls, bricks, items |
| **State** | Score, remaining lives, current level |
| **Functions** | Load levels, launch, handle collisions, check clear condition |

---

## 9. User Interface

### 9.1 Game Screen
| Component | Requirement |
|-----------|-------------|
| **Game Area** | 800x600 or larger, main rendering area |
| **Status Panel** | Level, score, time, target display |
| **Control Panel** | Projectile selection, power slider, fire button |

### 9.2 Input Handling
| Input | Action |
|------|--------|
| Left Mouse Button | Start charge / fire |
| Right Mouse Button | Camera pan |
| Mouse Wheel | Zoom in/out |
| Arrow Up/Down | Adjust angle |
| Arrow Left/Right | Adjust power |
| SPACE | Fire / pause |
| 1-4 | Select projectile type |
| R | Restart level |
| ESC | Toggle pause |

### 9.3 Visual Effects
| Effect | Requirement |
|--------|-------------|
| **Trajectory** | Show projectile path (semi-transparent) |
| **Prediction Line** | Show predicted trajectory while charging (dashed line) |
| **Explosion** | Particle + shockwave |
| **Camera Shake** | Proportional to impact |
| **Power Gauge** | Color change (green→red) |

---

## 10. Level System

### 10.1 Level Configuration
| Item | Requirement |
|------|-------------|
| **Attributes** | Level number, name, goal description |
| **Content** | Target placement, max shots, cannon position, time limit |

### 10.2 Cannon Game Level Examples
| Level | Name | Shots | Feature |
|------|------|-------|---------|
| 1 | Target Practice | 3 | Basic practice |
| 2 | Tower Demolition | 2 | Tower structure |
| 3 | Chain Reaction | 1 | TNT chain explosion |
| 4 | Domino Rally | 1 | Domino effect |
| 5 | Fortress Siege | 4 | Complex structures |

### 10.3 Brick Breaker Level Examples
| Level | Name | Brick Layout | Feature |
|------|------|--------------|---------|
| 1 | First Break | 3x5 basic | Basic practice |
| 2 | Double Layer | 2-color 2 rows | Reinforced bricks |
| 3 | Moving Target | Moving bricks | Uses BoundedBox |
| 4 | Fortress | Steel + unbreakable | Strategic destruction |
| 5 | Power Rush | Many items | Various items |

### 10.4 Level Progression
| Item | Requirement |
|------|-------------|
| **Unlock** | Unlock next level after clearing previous |
| **Bonus Score** | Remaining time × 10 + remaining shots × 50 |
| **Save** | Save/load level progress |

---

## 11. Non-Functional Requirements

### 11.1 Performance
| Item | Requirement |
|------|-------------|
| **FPS** | Maintain at least 60 FPS |
| **Object Count** | Handle 100+ objects simultaneously |
| **Response Time** | Respond to input within 16 ms |

### 11.2 Quality
| Item | Requirement |
|------|-------------|
| **Test Coverage** | 80%+ for key logic |
| **Documentation** | Public API documentation |
| **Logging** | Log key events |

---

## 12. Completion Criteria

### 12.1 Cannon Game
- [ ] Implement core cannon game features
- [ ] Implement at least 5 levels
- [ ] Implement 2+ game modes
- [ ] Apply physics simulation
- [ ] Complete UI/UX

### 12.2 Brick Breaker Game
- [ ] Implement paddle, ball, brick basics
- [ ] Implement at least 5 levels
- [ ] Implement various brick types
- [ ] Implement item system
- [ ] Implement moving bricks (BoundedBox)

### 12.3 Common
- [ ] Test coverage 80%+
- [ ] Documentation complete

---

## Appendix A: Physics Formula Reference

### A.1 Physics Formulas
```
# Gravity
F = m × g

# Projectile motion
x = x₀ + vx × t
y = y₀ + vy × t + 0.5 × g × t²

# Restitution
v' = -v × e (0 ≤ e ≤ 1)

# Explosion damage
damageRatio = 1 - (distance / explosionRadius)
damage = damageRatio × baseDamage

# Elastic collision impulse
J = (1+e) × v_rel / (1/m₁ + 1/m₂)
```

### A.2 Angle Calculation
```
# Compute angle from mouse position
angle = atan2(mouseY - cannonY, mouseX - cannonX)

# Convert angle to velocity
vx = cos(angle) × power
vy = sin(angle) × power
```

---

## Appendix B: Glossary

| Term | Definition |
|------|------------|
| Delta Time | Time interval between the previous and current frame |
| Restitution | Ratio of energy preserved in a collision |
| Drag | Deceleration force due to air resistance |
| Trajectory | Path of a projectile |
| Bounds | Collision area of an object |

---

*This document may be updated as the project evolves.*

**Document Version**: 2.0
**Created**: 2025-01-01
**Updated**: 2025-01-09
