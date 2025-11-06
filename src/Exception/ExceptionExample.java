package Exception;


import java.util.Scanner;

public class ExceptionExample {
    public static void main(String[] args) {
        int[] arr={1,2,3,4,5};
        System.out.println("Take input for arthemetic operation");
        Scanner sc=new Scanner(System.in);
        int n1= sc.nextInt();
        int n2=sc.nextInt();

        try {
            int result=100/n1;

            System.out.println(result);

            System.out.println("Get array at index :"+ arr[n2]);

        }catch (ArithmeticException | ArrayIndexOutOfBoundsException e ){
            System.out.println("exception occured " + e.getMessage());
        }


    }
}
