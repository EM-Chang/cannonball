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
├─ SingleBallDemo (com.nhnacademy.cannongame.SmallDemo.SingleBallDemo)
├─ PaintableBallDrawDemo (com.nhnacademy.cannongame.SmallDemo.PaintableBallDrawDemo)
├─ WorldDrawDemo (com.nhnacademy.cannongame.SmallDemo.WorldDrawDemo)
├─ CollisionVisualDemo (com.nhnacademy.cannongame.SmallDemo.CollisionVisualDemo)
├─ AddRandomBallDemo (com.nhnacademy.cannongame.SmallDemo.AddRandomBallDemo)
├─ BasicBoundedWorldApp (com.nhnacademy.cannongame.BoundedWorldMVP.BasicBoundedWorldApp)
├─ MovableWorldApp (com.nhnacademy.cannongame.MovableWorldMVP.MovableWorldApp)
└─ AdvancedCollisionApp (com.nhnacademy.cannongame.BoundedWorldMVP.AdvancedCollisionApp)
```
