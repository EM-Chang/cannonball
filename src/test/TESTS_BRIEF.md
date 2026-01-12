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
