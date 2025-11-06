package JavaGenerics;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;

class GenericExceptionWrapper<T> {}

class WrapperException extends Exception {
    GenericExceptionWrapper<String> wrapper = new GenericExceptionWrapper<>();
}

public class ParametrizedTypeDemo {
    public static void main(String[] args) throws NoSuchFieldException {
        // Get the field type using reflection
        Type fieldType = WrapperException.class.getDeclaredField("wrapper").getGenericType();

        // Check if it's a parameterized type
        if (fieldType instanceof ParameterizedType) {
            ParameterizedType parameterizedType = (ParameterizedType) fieldType;

            // Print raw type and actual type argument
            System.out.println("Raw Type: " + parameterizedType.getRawType());
            System.out.println("Actual Type Argument: " + parameterizedType.getActualTypeArguments()[0]);
            System.out.println(fieldType.getClass());
            System.out.println(ParameterizedType.class.getClass());
        }
    }
}
