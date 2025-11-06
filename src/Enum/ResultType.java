package Enum;
enum Result{
    FAILED,
    SUCCED;

    public <T> void printResult(T input){
        System.out.println("Result : "+input);
    }
}

public class ResultType {
    public static void main(String[] args) {
        Result result=Result.SUCCED;
        result.printResult("Got Selected in TSYS");
        result.printResult("Offering Package");
        result.printResult(18);
    }
}
