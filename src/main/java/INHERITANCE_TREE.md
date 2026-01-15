# Inheritance Tree

## com.nhnacademy.common.world.Ball
```
Ball
└─ PaintableBall (com.nhnacademy.common.world.PaintableBall)
   ├─ MovableBall (com.nhnacademy.common.world.MovableBall)
   │  └─ BoundedBall (com.nhnacademy.common.world.BoundedBall)
   └─ MovableBallV2 (com.nhnacademy.common.world.MovableBallV2)

AbstractBall
└─ SimpleMovableBall (com.nhnacademy.common.world.SimpleMovableBall)
```

## com.nhnacademy.common.behaviorcontracts.Boundable
```
Boundable
└─ Collidable (com.nhnacademy.common.behaviorcontracts.Collidable)
```

## com.nhnacademy.common.behaviorcontracts.CollisionAction
```
CollisionAction (enum)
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

## com.nhnacademy.common.world.World
```
World
└─ MovableWorld (com.nhnacademy.common.world.MovableWorld)
   └─ BoundedWorld (com.nhnacademy.common.world.BoundedWorld)
```

## com.nhnacademy.common.world.Box
```
Box
└─ MovableBox (com.nhnacademy.common.world.MovableBox)
```

## javafx.application.Application
```
Application
├─ SingleBallDemo (com.nhnacademy.games.SmallDemo.SingleBallDemo)
├─ PaintableBallDrawDemo (com.nhnacademy.games.SmallDemo.PaintableBallDrawDemo)
├─ WorldDrawDemo (com.nhnacademy.games.SmallDemo.WorldDrawDemo)
├─ CollisionVisualDemo (com.nhnacademy.games.SmallDemo.CollisionVisualDemo)
├─ AddRandomBallDemo (com.nhnacademy.games.SmallDemo.AddRandomBallDemo)
├─ BasicBoundedWorldApp (com.nhnacademy.games.BoundedWorldMVP.BasicBoundedWorldApp)
├─ MovableWorldApp (com.nhnacademy.games.MovableWorldMVP.MovableWorldApp)
└─ AdvancedCollisionApp (com.nhnacademy.games.BoundedWorldMVP.AdvancedCollisionApp)
```
