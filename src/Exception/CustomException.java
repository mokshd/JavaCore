package Exception;

class AgeException extends Exception{
    public AgeException(String msg){
        super(msg);
    }
}
public class CustomException {
    public static void main(String[] args) {
        checkAge(17);
    }

    private static void checkAge(int i) {
        try{
            if(i<18){
                throw new AgeException("get biigger and bulky brother");
            }
        }catch (AgeException e){
            System.out.println(e.getMessage());
        }

    }
}
