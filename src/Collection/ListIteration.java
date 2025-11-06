package Collection;

import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

public class ListIteration {
    public static void main(String[] args) {
        List<String> names = Arrays.asList("Alice", "Bob", "Charlie");

        for( String s:names){
            System.out.println(s);
        }

        names.stream().forEach(System.out::println);

        Iterator<String> it=names.iterator();
        while (it.hasNext()){
            System.out.println(it.next());
        }

    }
}
