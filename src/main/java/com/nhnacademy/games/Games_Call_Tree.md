# Games Call Tree

```
com.nhnacademy.games.cannonPlay
└─ CannonGameWithPane (main)
   ├─ CannonGame: owns CannonGameWorld, runs loop, handles input
   │  ├─ CannonGameWorld: updates physics objects, collisions, scoring
   │  │  └─ uses RenderContext for rendering
   │  │     └─ implemented by GraphicsContextAdapter
   │  ├─ Cannon: aims/charges and fires Projectile
   │  └─ LevelDesigner: builds default Level data
   └─ ExternalEffectControls: binds UI controls to PhysicsWorld settings

com.nhnacademy.games.breakout
└─ BreakoutGame (main)
   ├─ game loop: updateGame -> BreakoutWorld.update -> render + UI
   ├─ LevelManager: provides level configs and brick probabilities
   └─ BreakoutWorld: updates balls/bricks/powerups and renders each frame
      ├─ implements BreakoutGameContext
      ├─ uses RenderContext for rendering
      │  └─ implemented by GraphicsContextAdapter
      ├─ BreakoutPaddle: paddle entity used for input and collisions
      └─ ExplosionEffect: transient effect for brick explosions


```
