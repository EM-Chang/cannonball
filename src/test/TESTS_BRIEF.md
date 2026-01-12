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
