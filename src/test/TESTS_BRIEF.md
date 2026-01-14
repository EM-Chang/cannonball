# Tests Brief

## com.nhnacademy.common.BallTest
- Constructor stores center/radius correctly.
- Convenience constructor builds center from x/y.
- Radius validation rejects zero or negative values.
- Null center is rejected.
- moveTo(...) updates center and rejects null.
- contains(...) returns true for inside and boundary points, false for outside points.
- getArea returns pi * r^2.

## com.nhnacademy.common.PaintableBallTest
- PaintableBall is an instance of Ball.
- Constructor stores center/radius/color.
- Default color is RED when color not provided.
- Null color rejected in constructor and setColor.
- setColor updates the color.
- Inherited methods (getCenter/getRadius/moveTo(...)/contains(...)) work.

## com.nhnacademy.common.PointTest
- Constructor sets x/y.
- Getters return stored values.
- distanceTo(...) returns expected distance.
- Fields are final and no setters exist (reflection check).

## com.nhnacademy.common.WorldTest
- Constructor stores width/height.
- Invalid width/height throws.
- add(...) increases count; null/out-of-bounds throws.
- remove(...) decreases count; missing ball throws.
- clear() resets count to 0.
- getBalls() returns a defensive copy.
- In-bounds and boundary-touching balls are accepted.

## com.nhnacademy.common.WorldDrawTest
- draw(...) executes without exception.
- draw(...) works with an empty world.
- draw(...) draws all balls in the world.

## com.nhnacademy.common.Vector2DTest
- Constructor stores x/y.
- Default constructor creates a zero vector.
- add(...) and subtract(...) return expected results.
- multiply(...) scales the vector correctly.
- divide(...) scales the vector correctly and rejects zero.
- magnitude() returns the expected length.
- normalize() returns a unit vector and keeps zero vector unchanged.
- dot(...) returns the expected value.
- cross(...) returns the expected value.
- angle(...) returns expected radians.
- rotate(...) returns expected rotated vectors.
- fromPolar(...) creates expected vectors.
- Operations do not mutate the original vector.

## com.nhnacademy.common.Vector2DExtendedTest
- Vector creation and static factories behave correctly.
- fromPolar(...) creates expected vectors.
- add/subtract/multiply/divide produce expected components.
- magnitude/angle/normalize return expected results.
- dot/cross and distance/projection are correct.
- rotate(...) handles 90/180 degrees.
- equals/hashCode/toString behave as expected.

## com.nhnacademy.common.MovableWorldTest
- MovableWorld is a World and stores width/height.
- add(...) increases ball count.
- update(...) moves MovableBall instances.
- update(...) moves multiple balls correctly.
- update(...) does not move static Ball instances.
- Parent methods (add/remove/getBalls) work.

## com.nhnacademy.common.BoundedBallTest
- Default bounds allow free movement without clamping.
- Wall collisions reflect velocity and clamp position.
- Constructor initializes center/radius/color.
- Inheritance and parent behavior still work.

## com.nhnacademy.common.BoundedWorldTest
- Constructor stores width/height.
- add(...) sets bounds on BoundedBall instances.
- update(...) handles wall collisions on all sides and corners.
- update(...) resolves ball collisions, conserves momentum, and separates overlaps.
- update(...) handles multi-ball collisions and integration flow.
- Inheritance from MovableWorld/World is confirmed.

## com.nhnacademy.common.BallCollisionTest
- areColliding(...) returns true for overlap and false for separation.
- resolveElasticCollision(...) conserves momentum.
- separateBalls(...) removes overlap.

## com.nhnacademy.common.CollisionDetectorTest
- checkWallCollision(...) returns null when no collision.
- checkWallCollision(...) detects left wall and penetration depth.

## com.nhnacademy.common.WallCollisionTest
- checkWallCollision(...) returns null for no collision, then LEFT for left boundary.

## com.nhnacademy.common.BoundsTest
- RectangleBounds and CircleBounds store coordinates correctly.
- contains(...) and intersects(...) return expected results.
- Invalid sizes are rejected.

## com.nhnacademy.common.BoundsFactoryTest
- Factory creates CircleBounds and RectangleBounds with expected values.
- Factory method pattern supports polymorphic use.
- Invalid parameters are rejected.
- Direct vs factory creation is consistent.

## com.nhnacademy.common.AbstractBallTest
- AbstractBall is abstract and stores center/radius.
- Template method calls performUpdate and updates position.
- Velocity accessors behave as expected.
- Bounds are updated with CircleBounds.
- Multiple updates accumulate movement.

## com.nhnacademy.common.AbstractTypeTest
- Vector operations, bounds containment, and AbstractBall update flow work together.

## com.nhnacademy.common.BallFactoryTest
- SimpleBallFactory creates SimpleMovableBall.
- BoundedBallFactory creates BoundedBall.
- createRandomBalls returns correct count within bounds.
- Polymorphic factory usage works.

## com.nhnacademy.common.PaintableTest
- Ball and Box implement Paintable.
- Paintable objects can be managed polymorphically in a list.

## com.nhnacademy.common.MovableTest
- Ball implements Movable.
- Velocity setters/getters work.
- move(...) updates position based on velocity.
