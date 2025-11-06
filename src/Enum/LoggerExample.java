package Enum;

enum Logger{
    INSTANCE;

    public boolean debugEnable= true;

    Logger(){
        System.out.println("Logging Started");
    }

    public void logInfo(String msg){
        System.out.println("[INFO] "+msg);
    }
    public void logError(String msg){
        System.out.println("[ERROR] "+msg);
    }
    public void logDebug(String msg){
        if(debugEnable){
        System.out.println("[DEBUG] "+msg);
        }
    }
    public void setDebugEnable(boolean status){
        debugEnable=status;
    }
}

public class LoggerExample {
    public static void main(String[] args) {
        Logger logger=Logger.INSTANCE;
        logger.logInfo("Moksh Waiting For TSYS Call");
        logger.logInfo("Recieved Call .........");
        logger.logInfo("Congratulated for the selection!!");
        logger.setDebugEnable(false);
        logger.logDebug("cant log");
        logger.setDebugEnable(true);
        logger.logDebug("Yeh its me buddy");

    }
}
