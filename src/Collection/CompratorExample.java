package Collection;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

class Student {
    String name;
    int age;

    public Student(String name, int age, double marks) {
        this.name = name;
        this.age = age;
        this.marks = marks;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public double getMarks() {
        return marks;
    }

    public void setMarks(double marks) {
        this.marks = marks;
    }

    double marks;

    @Override
    public String toString() {
        return "Student{" +
                "name='" + name + '\'' +
                ", age=" + age +
                ", marks=" + marks +
                '}';
    }
// constructor, getters, toString()
}

class Employee {
    String name;
    double salary;
    int age;

    @Override
    public String toString() {
        return "Employee{" +
                "name='" + name + '\'' +
                ", salary=" + salary +
                ", age=" + age +
                '}';
    }

    public String getName() {
        return name;
    }

    public double getSalary() {
        return salary;
    }

    public int getAge() {
        return age;
    }

    public Employee(String name, double salary, int age) {
        this.name = name;
        this.salary = salary;
        this.age = age;
    }
}
public class CompratorExample {
    public static void main(String[] args) {
        List<Employee> emps = Arrays.asList(
                new Employee("Rahul", 55000, 28),
                new Employee("Sneha", 70000, 30),
                new Employee("Aman", 45000, 25),
                new Employee("Vikram", 90000, 35),
                new Employee("Nisha", 80000, 29)
        );

//      students.sort(Comparator.comparing(Student::getName));
//        System.out.println(students.stream().sorted(Comparator.comparingDouble(Student::getMarks).reversed()).limit(2).collect(Collectors.toList()));
//        System.out.println(students.stream().sorted(Comparator.comparingDouble(Student::getMarks).reversed().thenComparingInt(Student::getAge).thenComparing(Student::getName)).collect(Collectors.toMap(Student::getName,Student::getMarks)));
        System.out.println(emps.stream().sorted((x,y)->Double.compare(y.getSalary(), x.getSalary())).map(Employee::getName).limit(3).collect(Collectors.toList()));

    }
}
