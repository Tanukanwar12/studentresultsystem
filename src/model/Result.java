package model;

public class Result {

    private int rollNo;
    private int subject1;
    private int subject2;
    private int subject3;
    private int total;
    private double percentage;
    private String grade;

    public Result(int rollNo, int subject1, int subject2, int subject3) {
        this.rollNo = rollNo;
        this.subject1 = subject1;
        this.subject2 = subject2;
        this.subject3 = subject3;

        this.total = subject1 + subject2 + subject3;
        this.percentage = total / 3.0;
        this.grade = calculateGrade();
    }

    private String calculateGrade() {
        if (percentage >= 90) return "A+";
        else if (percentage >= 75) return "A";
        else if (percentage >= 60) return "B";
        else if (percentage >= 40) return "C";
        else return "F";
    }

    public int getRollNo() { return rollNo; }
    public int getSubject1() { return subject1; }
    public int getSubject2() { return subject2; }
    public int getSubject3() { return subject3; }
    public int getTotal() { return total; }
    public double getPercentage() { return percentage; }
    public String getGrade() { return grade; }
}
