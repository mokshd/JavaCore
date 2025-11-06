package Clonning;

import java.io.*;
import java.util.Objects;

class Student2 implements Serializable{

    private static final Long serialVersionUID=1L;

    String name;
    Address2 address;

    public Student2(String name, Address2 address) {
        this.name = name;
        this.address = address;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }

    public Address2 getAddress() {
        return address;
    }

    public void setAddress(Address2 address) {
        this.address = address;
    }

    @Override
    public String toString() {
        return "Student2{" +
                "name='" + name + '\'' +
                ", address=" + address +
                '}';
    }
//    @Override
//    public boolean equals(Object o) {
//        if (this == o) return true;
//        if (o == null || getClass() != o.getClass()) return false;
//        Student2 student2 = (Student2) o;
//        return Objects.equals(name, student2.name) && Objects.equals(address, student2.address);
//    }
//
//    @Override
//    public int hashCode() {
//        return Objects.hash(name, address);
//    }

}

class Address2 implements Serializable{

    private static final Long serialVersionUID=1L;

    String city;
    String state;

    @Override
    public String toString() {
        return "Address2{" +
                "city='" + city + '\'' +
                ", state='" + state + '\'' +
                '}';
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getState() {
        return state;
    }

//    @Override
//    public boolean equals(Object o) {
//        if (this == o) return true;
//        if (o == null || getClass() != o.getClass()) return false;
//        Address2 address2 = (Address2) o;
//        return Objects.equals(city, address2.city) && Objects.equals(state, address2.state);
//    }
//
//    @Override
//    public int hashCode() {
//        return Objects.hash(city, state);
//    }

    public void setState(String state) {
        this.state = state;
    }

    public Address2(String city, String state) {
        this.city = city;
        this.state = state;
    }
}
public class ClonningUsingSerializable {
    public static void main(String[] args) throws IOException, ClassNotFoundException {
        Address2 address2=new Address2("Ghaziabad","UP");
        Student2 student2=new Student2("Moksh",address2);

        ByteArrayOutputStream bos = new ByteArrayOutputStream();
        ObjectOutputStream os=new ObjectOutputStream(bos);
        os.writeObject(student2);
        os.flush();

        ByteArrayInputStream bis=new ByteArrayInputStream(bos.toByteArray());
        ObjectInputStream is=new ObjectInputStream(bis);
        Student2 s2=(Student2) is.readObject();

        student2.address.state="Mumbai";

        System.out.println(student2);
        System.out.println(s2);
        System.out.println(student2.hashCode());
        System.out.println(s2.hashCode());



    }
}
