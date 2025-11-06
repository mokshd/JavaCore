package Enum;

enum Operations{
    ADD{
        @Override
        public int apply(int a, int b) {
            return a+b;
        }
    },
    MULTIPLY{
        @Override
        public int apply(int a, int b) {
            return a*b;
        }
    };
    public abstract int apply(int a,int b);
}
public class EnumMethodOverrindingExample {

    public static void main(String[] args) {
        System.out.println(Operations.ADD.apply(1,2));
        System.out.println(Operations.MULTIPLY.apply(1,2));

    }

}
