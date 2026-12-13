package com.jdc.patterns;

public class GuardLabelDemo {

    // Without Using Guard
    public static String getTypeInfo(Object obj) {
        return switch (obj) {
            case String str -> {
                if(str.isBlank()) {
                    yield "Object is a blank string";
                }
                yield "Object is a String";
            }
            default -> "Object is not a String";
        };
    }

    // Using Guard
    public static String getTypeInfo2(Object obj) {
        return switch (obj) {
            case String str when str.isBlank() -> "Object is a Blank String";
            case String _ -> "Object is a String";
            default -> "Object is not a String";
        };
    }
}
