package Enum;

import java.util.Arrays;

enum Status {
    NEW(1,"New Order"),
    PROCESSING(2,"Order Processing") ,
    COMPLETED(3,"Order Completed");

    private int code;
    private  String desc;

    Status(int code,String desc){
        this.code=code;
        this.desc=desc;
    }

    public int getCode(){
        return code;
    }
    public  String getDesc(){
        return desc;
    }

    public static Status fromCode(int code){
        return Arrays.stream(Status.values()).filter(x->x.getCode()==code).findFirst().get();
    }
}
public class StatusExample{
    public static void main(String[] args) {
        Status s=Status.NEW;
        System.out.println(s.getCode());
        System.out.println(s.getDesc());
        System.out.println(Status.fromCode(1));
        Arrays.stream(Status.values()).forEach(status -> {
            System.out.println(status.getCode());
        });
    }
}
