package Oops;

import java.util.Objects;

class Employee{
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Employee employee = (Employee) o;
        return Objects.equals(name, employee.name) && Objects.equals(salary, employee.salary);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, salary);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Long getSalary() {
        return salary;
    }

    public void setSalary(Long salary) {
        if(this.salary+salary>0){
            this.salary=+salary;
        }
        System.out.println("Balance going below 0");

    }

    public Employee(String name, Long salary) {
        this.name = name;
        this.salary = salary;
    }

    String name;

    @Override
    public String toString() {
        return "Employee{" +
                "name='" + name + '\'' +
                ", salary=" + salary +
                '}';
    }

    Long salary;


}

public class Encapsulation {
    public static void main(String[] args) {
        Employee employee=new Employee("Moksh", 1800000L);
        System.out.println(employee);
        employee.setSalary(-190000000L);
        System.out.println(employee);
    }
}
