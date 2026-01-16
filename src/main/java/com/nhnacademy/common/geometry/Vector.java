package com.nhnacademy.common.geometry;

public abstract class Vector {

    // index로 축별 값을 읽어...(0=x, 1=y).
    public abstract double getAxisValue(int index);

    // 2 -> 2D, 3 -> 3D
    public abstract int getDimension();

    // magnitude가 클수록 공이 더 빠르게 움직입니다(속도+힘)
    public double magnitude() {
        double sum = 0;
        int dimension = getDimension();
        for (int i = 0; i < dimension; i++) {
            double value = getAxisValue(i);
            sum += value * value;
        }
        return Math.sqrt(sum);
    }

    public abstract Vector normalize();

    public double dot(Vector other) {
        // 내적은 두 벡터가 같은 방향을 향하는 정도를 나타냅니다.
        if (other == null) {
            throw new IllegalArgumentException("other must not be null");
        }
        if (other.getDimension() != getDimension()) {
            throw new IllegalArgumentException("dimension mismatch");
        }
        double sum = 0;
        int dimension = getDimension();
        for (int i = 0; i < dimension; i++) {
            sum += getAxisValue(i) * other.getAxisValue(i);
        }
        return sum;
    }
}
