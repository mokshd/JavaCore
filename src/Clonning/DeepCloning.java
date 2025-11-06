package Clonning;

public class DeepCloning {
    public static void main(String[] args) throws CloneNotSupportedException {
        Address1 address = new Address1(101, "Delhi");
        Student1 student1 = new Student1(1, "Moksh", address);

        // Perform deep clone
        Student1 student2 = (Student1) student1.clone();

        System.out.println("Before modification:");
        System.out.println("Clonning.Student1: " + student1);
        System.out.println("Student2: " + student2);

        // Modify clone’s address
        student2.getStudentAddress().setAddress("Noida");

        System.out.println("\nAfter modifying clone's address:");
        System.out.println("Clonning.Student1: " + student1);
        System.out.println("Student2: " + student2);
    }
}

class Student1 implements Cloneable {

    private Integer studentId;
    private String studentName;
    private Address1 studentAddress;

    public Student1(Integer studentId, String studentName, Address1 studentAddress) {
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

    public Address1 getStudentAddress() {
        return studentAddress;
    }

    @Override
    protected Object clone() throws CloneNotSupportedException {
        // Step 1: Shallow clone the Clonning.Student object
        Student1 cloneObj = (Student1) super.clone();

        // Step 2: Deep clone the Clonning.Address object
        cloneObj.studentAddress = (Address1) studentAddress.clone();

        // Step 3: Return the deep-cloned object
        return cloneObj;
    }

    @Override
    public String toString() {
        return "Clonning.Student{" +
                "studentId=" + studentId +
                ", studentName='" + studentName + '\'' +
                ", studentAddress=" + studentAddress +
                '}';
    }
}

class Address1 implements Cloneable {
    private Integer id;
    private String address;

    public Address1(Integer id, String address) {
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
    protected Object clone() throws CloneNotSupportedException {
        return super.clone();
    }

    @Override
    public String toString() {
        return "Clonning.Address{" +
                "id=" + id +
                ", address='" + address + '\'' +
                '}';
    }
}
