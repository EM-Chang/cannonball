# Inheritance Tree

## com.nhnacademy.common.world.Balls.Ball
```
Ball
├─ PaintableBall (com.nhnacademy.common.world.Balls.PaintableBall)
│  ├─ MovableBall (com.nhnacademy.common.world.Balls.MovableBall)
│  │  └─ BoundedBall (com.nhnacademy.common.world.Balls.BoundedBall)
│  └─ MovableBallV2 (com.nhnacademy.common.studyLab.MovableBallV2)
├─ PhysicsBall (com.nhnacademy.common.world.Balls.PhysicsBall)
│  └─ Projectile (com.nhnacademy.common.world.Balls.Projectile)
├─ FireBall (com.nhnacademy.common.studyLab.FireBall)
└─ PowerUp (com.nhnacademy.common.world.Balls.PowerUp)

AbstractBall
└─ SimpleMovableBall (com.nhnacademy.common.world.Balls.SimpleMovableBall)
```

## com.nhnacademy.common.behaviorcontracts.worldcontracts.Boundable
```
Boundable
└─ Collidable (com.nhnacademy.common.behaviorcontracts.worldcontracts.Collidable)
```

## com.nhnacademy.common.behaviorcontracts.worldcontracts.Collidable.CollisionAction
```
Collidable.CollisionAction (enum)
```

## com.nhnacademy.common.geometry.Vector
```
Vector
└─ Vector2D (com.nhnacademy.common.geometry.Vector2D)
```

## com.nhnacademy.common.geometry.Bounds
```
Bounds
├─ CircleBounds (com.nhnacademy.common.geometry.CircleBounds)
└─ RectangleBounds (com.nhnacademy.common.geometry.RectangleBounds)
```

## com.nhnacademy.common.studyLab.Triangle
```
Triangle (com.nhnacademy.common.studyLab.Triangle)
```

## com.nhnacademy.common.world.World
```
World
└─ MovableWorld (com.nhnacademy.common.world.MovableWorld)
   └─ BoundedWorld (com.nhnacademy.common.world.BoundedWorld)
```

## com.nhnacademy.common.world.Balls.Box
```
Box
├─ MovableBox (com.nhnacademy.common.world.Balls.MovableBox)
└─ BreakoutPaddle (com.nhnacademy.games.breakout.BreakoutPaddle)
```

## com.nhnacademy.common.world.staticForWorld.StaticObject
```
StaticObject
├─ SimpleBrick (com.nhnacademy.common.world.staticForWorld.SimpleBrick)
│  ├─ MultiHitBrick (com.nhnacademy.common.world.staticForWorld.MultiHitBrick)
│  │  └─ BossBrick (com.nhnacademy.common.studyLab.BossBrick)
│  ├─ ExplodingBrick (com.nhnacademy.common.world.staticForWorld.ExplodingBrick)
│  └─ PowerUpBrick (com.nhnacademy.common.world.staticForWorld.PowerUpBrick)
├─ UnbreakableBrick (com.nhnacademy.common.world.staticForWorld.UnbreakableBrick)
└─ Target (com.nhnacademy.common.world.staticForWorld.Target)
```

## com.nhnacademy.common.externalEffect.PhysicsObject
```
PhysicsObject
└─ PhysicsBall (com.nhnacademy.common.world.Balls.PhysicsBall)
   └─ Projectile (com.nhnacademy.common.world.Balls.Projectile)
```

## com.nhnacademy.common.externalEffect.PhysicsWorld
```
PhysicsWorld
└─ CannonGameWorld (com.nhnacademy.common.world.CannonGameWorld)
```

## javafx.application.Application
```
Application
├─ SingleBallDemo (com.nhnacademy.games.SmallDemo.SingleBallDemo)
├─ PaintableBallDrawDemo (com.nhnacademy.games.SmallDemo.PaintableBallDrawDemo)
├─ WorldDrawDemo (com.nhnacademy.games.SmallDemo.WorldDrawDemo)
├─ CollisionVisualDemo (com.nhnacademy.games.SmallDemo.CollisionVisualDemo)
├─ AddRandomBallDemo (com.nhnacademy.games.SmallDemo.AddRandomBallDemo)
├─ PaddleDemo (com.nhnacademy.games.SmallDemo.PaddleDemo)
├─ PowerUpDemo (com.nhnacademy.games.SmallDemo.PowerUpDemo)
├─ ExternalEffectSandbox (com.nhnacademy.games.SmallDemo.ExternalEffectSandbox)
├─ BasicBoundedWorldApp (com.nhnacademy.games.BoundedWorldMVP.BasicBoundedWorldApp)
├─ MovableWorldApp (com.nhnacademy.games.MovableWorldMVP.MovableWorldApp)
├─ AdvancedCollisionApp (com.nhnacademy.games.BoundedWorldMVP.AdvancedCollisionApp)
├─ SimpleWorldApp (com.nhnacademy.games.SimpleWorldMVP.SimpleWorldApp)
├─ BreakoutWorldDemo (com.nhnacademy.games.breakout.BreakoutWorldDemo)
├─ BreakoutGame (com.nhnacademy.games.breakout.studyLab.BreakoutGame)
├─ GameWithInputManager (com.nhnacademy.games.GameWithInputManagerMVP.GameWithInputManager)
├─ CannonGame (com.nhnacademy.games.cannonball.CannonGame)
└─ CannonGameWithPane (com.nhnacademy.games.cannonball.CannonGameWithPane)
```
