package JavaGenerics;

class MaxValue{


    public static <T extends  Comparable> T getMaxVal(T a,T b){
        return a.compareTo(b)>0?a:b;
    }
}

public class GenericBound {
    public static void main(String[] args) {

        Integer maxInt = MaxValue.getMaxVal(10, 2);
        System.out.println("Max Integer: " + maxInt); // Output: 20

        // String comparison
        String maxStr = MaxValue.getMaxVal("Apple", "Moksh");
        System.out.println("Max String: " + maxStr); // Output: Moksh

    }
}
