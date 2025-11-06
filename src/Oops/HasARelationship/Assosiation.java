package Oops.HasARelationship;

import java.util.ArrayList;
import java.util.List;

class Student{
    public Student(String name) {
        this.name = name;
        this.teachers =new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public List<Teacher> getTeachers() {
        return teachers;
    }

    private String name;
   private List<Teacher> teachers;

   public void addTeacher(Teacher teacher){
       if(!teachers.contains(teacher)){
           teachers.add(teacher);
           teacher.addStudent(this);
       }
   }
}

class Teacher{
    public String getName() {
        return name;
    }

    public List<Student> getStudents() {
        return students;
    }

    public Teacher(String name) {
        this.name = name;
        this.students=new ArrayList<>();
    }

    private String name;
    private List<Student> students;


    public void addStudent(Student student) {
        if(!students.contains(student)){
            students.add(student);
            student.addTeacher(this);
        }
    }
}

public class Assosiation {

    public static void main(String[] args) {
        Teacher alice = new Teacher("Alice");
        Teacher bob = new Teacher("Bob");

        // Create students
        Student john = new Student("John");
        Student mary = new Student("Mary");
        Student steve = new Student("Steve");

        // Set up associations
        alice.addStudent(john);
        alice.addStudent(mary);
        bob.addStudent(john);
        bob.addStudent(steve);

        for (Teacher teacher:List.of(alice,bob)){
            System.out.println("Teacher name: " +teacher.getName());
            teacher.getStudents().stream().forEach(x-> System.out.println("Student Name : "+x.getName()));
        }
        for (Student student:List.of(john,mary,steve)){
            System.out.println("Student name: " +student.getName());
            student.getTeachers().stream().forEach(x-> System.out.println("Teacher Name : "+x.getName()));
        }
    }
}
