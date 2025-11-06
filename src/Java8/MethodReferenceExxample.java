package Java8;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

class Person{
    private final String name;

    Person(String name){
        this.name=name;
    }

    @Override
    public String toString() {
        return "Person{" +
                "name='" + name + '\'' +
                '}';
    }

    public String getName() {
        return name;
    }
}

class Calculator{
    public static int square(int x){
        return x*x;
    }
    public int cube(int x){
        return x*x*x;
    }


}
public class MethodReferenceExxample {
    public static void main(String[] args) {
        List<Integer> list= Arrays.asList(1,2,3,4,5,6);
        List<Integer> a=list.stream().map(Calculator::square).collect(Collectors.toList());
        System.out.println(a);
        Calculator calculator=new Calculator();
        list.stream().map(calculator::cube).forEach(System.out::print);
        String[] names={"moksh","sajal","shubham","shreya"};
        List<Person> personObj= Arrays.stream(names).map(Person::new).collect(Collectors.toList());
        System.out.println(personObj);
        List<String>nameInUppercase=personObj.stream().map(Person::getName).map(String::toUpperCase).collect(Collectors.toList());
        System.out.println(nameInUppercase);

    }

}
