package InnerClass;

import java.util.ArrayList;
import java.util.List;

class University{

    static class Department{
        String name;
        String head;

        public Department(String name, String head) {
            this.name = name;
            this.head = head;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public String getHead() {
            return head;
        }

        public void setHead(String head) {
            this.head = head;
        }

        @Override
        public String toString() {
            return "Department{" +
                    "name='" + name + '\'' +
                    ", head='" + head + '\'' +
                    '}';
        }
    }
}
public class StaticInnerClass {

    public static void main(String[] args) {
        University.Department department=new University.Department("IT","MOKSH");
        System.out.println(department);
    }
}
