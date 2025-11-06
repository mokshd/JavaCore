package Clonning;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

final class ImmutableClass {

    private final Long studentId;
    private final String name;
    private final List<Subject> subjectList;

    public ImmutableClass(Long studentId, String name, List<Subject> subjectList) {
        this.studentId = studentId;
        this.name = name;

        List<Subject> temp = new ArrayList<>();
        for (Subject s : subjectList) {
            // Deep copy — create a new immutable Clonning.Subject
            temp.add(new Subject(s.getSubjectId(), s.getSubjectName()));
        }
        this.subjectList = Collections.unmodifiableList(temp);
    }

    public Long getStudentId() {
        return this.studentId;
    }

    public String getName() {
        return this.name;
    }

    public List<Subject> getSubjectList() {
        return subjectList;
    }

    public static void main(String[] args) {
        Subject sub1 = new Subject(1L, "Hindi");
        Subject sub2 = new Subject(2L, "English");
        List<Subject> subList = Arrays.asList(sub1, sub2);

        ImmutableClass immutableClass = new ImmutableClass(1L, "Moksh", subList);

//        // Attempt to modify outside list
//        subList.add(new Clonning.Subject(3L, "Science")); // ❌ Will throw UnsupportedOperationException

//        // Attempt to modify returned list
//        immutableClass.getSubjectList().add(new Clonning.Subject(4L, "Math")); // ❌ Throws exception
//

    }
}

final class Subject {
    private final Long subjectId;
    private final String subjectName;

    public Subject(Long subjectId, String subjectName) {
        this.subjectId = subjectId;
        this.subjectName = subjectName;
    }

    public Long getSubjectId() {
        return subjectId;
    }

    public String getSubjectName() {
        return subjectName;
    }

    @Override
    public String toString() {
        return "Clonning.Subject{id=" + subjectId + ", name='" + subjectName + "'}";
    }
}
