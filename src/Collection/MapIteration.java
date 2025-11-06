package Collection;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public class MapIteration {
    public static void main(String[] args) {
        Map<Integer, String> map = new HashMap<>();
        map.put(1, "Apple");
        map.put(2, "Banana");
        map.put(3, "Cherry");

        for(Map.Entry<Integer,String> entry:map.entrySet()){
            System.out.println("Key : "+ entry.getKey() +" Value : "+entry.getValue());
        }
        map.forEach((key,value)->{
            System.out.println(key + value);
        });
        Iterator<Map.Entry<Integer,String>> it=map.entrySet().iterator();
        while (it.hasNext()){
            Map.Entry<Integer,String> entry=it.next();
            System.out.println("Key : "+ entry.getKey() +" Value : "+entry.getValue());
        }
    }
}
