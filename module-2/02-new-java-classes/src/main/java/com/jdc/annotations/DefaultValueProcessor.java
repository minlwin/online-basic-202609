package com.jdc.annotations;

public class DefaultValueProcessor {

    // set default value
    public static void setDefaultValue(Object object) {

        var fields = object.getClass().getDeclaredFields();

        for(var field : fields) {
            System.out.println(field.getType());
            var annotation = field.getDeclaredAnnotation(DefaultValue.class);

            if(null != annotation) {
                field.setAccessible(true);

                try {
                    if(field.get(object) == null) {
                        field.set(object, annotation.value());
                    }
                } catch (IllegalAccessException e) {
                    throw new RuntimeException(e);
                }
            }
        }
    }
}
