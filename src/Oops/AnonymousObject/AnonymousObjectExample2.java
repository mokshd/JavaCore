package Oops.AnonymousObject;

class Printer{
     void print(String input){
         System.out.println("Printing : " + input);
     }
}

public class AnonymousObjectExample2 {
    public static void main(String[] args) {
        printMsg(new Printer());
    }

    private static void printMsg(Printer p) {
        p.print("Work Hard , Result will be in my favour");
    }

}
