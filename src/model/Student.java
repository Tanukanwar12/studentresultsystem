package model;

public class Student {

    private int rollNo;
    private String name;
    private String studentClass;
    private String section;

    public Student(int rollNo, String name, String studentClass, String section) {
        this.rollNo = rollNo;
        this.name = name;
        this.studentClass = studentClass;
        this.section = section;
    }

    public int getRollNo() {
        return rollNo;
    }

    public String getName() {
        return name;
    }

    public String getStudentClass() {
        return studentClass;
    }

    public String getSection() {
        return section;
    }
}