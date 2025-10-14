package com.reflection;

import java.lang.reflect.Field;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class CustomReflectionCompare {

    public static  <T> void sortByField(List<T> list, String fieldName){
        if(list == null || list.isEmpty() || fieldName == null || fieldName.isBlank()){
            return;
        }

        Class<?> clazz = list.get(0).getClass();
        try {
            Field field = clazz.getDeclaredField(fieldName);
            field.setAccessible(true);
            Collections.sort(list, new Comparator<T>() {
                @Override
                public int compare(T o1, T o2) {
                    try {
                        Object value1 = field.get(o1);
                        Object value2 = field.get(o2);

                        if(value1 instanceof Comparable && value2 instanceof Comparable){
                            return ((Comparable) value1).compareTo(value2);
                        }
                    } catch (IllegalAccessException e) {
                        throw new RuntimeException(e);
                    }
                    return 0;
                }
            });
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
