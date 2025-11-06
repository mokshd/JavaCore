package Exception;

class LowLevelException extends Exception{
     LowLevelException(String msg){
         super(msg);
     }
}
class  HighLevelException extends  Exception{
    HighLevelException(String msg,Throwable cause){
        super(msg,cause);
    }
}
public class ExecptionChaining {
    public static void main(String[] args) {
        try {
            printTrace();
        } catch (HighLevelException e) {
            System.out.println(e.getMessage());
            System.out.println(e.getCause());
            e.printStackTrace();
        }
    }

    private static void printTrace() throws HighLevelException {
        try {
            throw new LowLevelException("Low level Execption Buddy");
        }catch (LowLevelException e){
            throw new HighLevelException("Its Me , You High level",e);
        }
    }
}
