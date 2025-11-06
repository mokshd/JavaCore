package Oops.HasARelationship;

import java.util.ArrayList;
import java.util.List;

class College{
    public College(String name) {
        this.name = name;
        this.departments=new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return "College{" +
                "name='" + name + '\'' +
                ", departments=" + departments +
                '}';
    }

    public List<Department> getDepartments() {
        return departments;
    }

    private String name ;
    List<Department> departments;

    public void addDepartment(Department name){
        if(!departments.contains(name)){
            departments.add(name);
        }
    }
}

class  Department{
    private String deptName;

    public String getDeptName() {
        return deptName;
    }

    public Department(String deptName) {
        this.deptName = deptName;
    }

    @Override
    public String toString() {
        return "Department{" +
                "deptName='" + deptName + '\'' +
                '}';
    }
}
public class Aggreagation {
    public static void main(String[] args) {
        Department csDept = new Department("Computer Science");
        Department mathDept = new Department("Mathematics");

        // Departments exist independently
        System.out.println("Departments before university:");
        System.out.println(csDept);
        System.out.println(mathDept);

        College uni = new College("ABES Engineering College");
        uni.addDepartment(csDept);
        uni.addDepartment(mathDept);
        System.out.println("\nUniversity and its departments:");
        System.out.println(uni);

        uni=null;

        System.out.println("\nDepartments after university is deleted:");
        System.out.println(csDept);
        System.out.println(mathDept);
    }
}
