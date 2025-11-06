package Clonning;

public class ShadowClonning {
    public static void main(String[] args) throws CloneNotSupportedException {
        Address address=new Address(1,"xyz");
        Student student1=new Student(1,"Moksh",address);
        Student student2= (Student) student1.clone();
        System.out.println("Before modification:");
        System.out.println("Student1: " + student1);
        System.out.println("Student2: " + student2);
        student2.getStudentAddress().setAddress("Noida");
        System.out.println("After modification:");
        System.out.println("Student1: " + student1);
        System.out.println("Student2: " + student2);

    }

}

class Student implements Cloneable {

    @Override
    public String toString() {
        return "Clonning.Student{" +
                "studentId=" + studentId +
                ", studentName='" + studentName + '\'' +
                ", studentAddress=" + studentAddress +
                '}';
    }

    private Integer studentId;
    private String studentName;
    private Address studentAddress;

    public Student(Integer studentId, String studentName, Address studentAddress) {
        this.studentId = studentId;
        this.studentName = studentName;
        this.studentAddress = studentAddress;
    }

    public Integer getStudentId() {
        return studentId;
    }

    public String getStudentName() {
        return studentName;
    }

    public Address getStudentAddress() {
        return studentAddress;
    }

    @Override
    protected Object clone() throws CloneNotSupportedException {
        return super.clone();
    }


}

class Address{
    public Address(Integer id, String address) {
        this.id = id;
        this.address = address;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    @Override
    public String toString() {
        return "Clonning.Address{" +
                "id=" + id +
                ", address='" + address + '\'' +
                '}';
    }

    Integer id;
     String address;
}
