package com.example.own_meal.enums;

public enum HeightUnit {
    CM,
    FT;
    // Phương thức để chuyển đổi chiều cao từ đơn vị hiện tại sang mét
    public Double toMeters(Double height) {
        if (this == CM) {
            // Chuyển từ cm sang mét
            return height / 100;
        } else if (this == FT) {
            // Chuyển từ ft sang mét
            return height * 0.3048;
        }
        throw new IllegalArgumentException("Unsupported height unit: " + this);
    }
}
