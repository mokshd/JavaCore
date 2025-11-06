package InnerClass;

class Calculator{

    int calculateSquare(int x){
        int n=x;
        class Square{
            int getSquare(int n){
                return n*n;
            }
        }
        Square square=new Square();
        return square.getSquare(n);
    }
}
public class LocalInnerClass {
    public static void main(String[] args) {
        Calculator calculator=new Calculator();
        System.out.println(calculator.calculateSquare(3));
    }
}
