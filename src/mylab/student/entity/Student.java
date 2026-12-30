package mylab.student.entity;

import mylab.student.exception.InvalidGradeException;

// 학생 정보를 담는 클래스.
// 필드를 private으로 숨기고 getter/setter로만 접근하게 한다(캡슐화).
public class Student {
    private String studentId;
    private String name;
    private String major;
    private int grade;

    // 학년은 setGrade()를 거쳐 저장해서 객체를 만들 때도 범위를 검사한다.
    public Student(String studentId, String name, String major, int grade) throws InvalidGradeException {
        this.studentId = studentId;
        this.name = name;
        this.major = major;
        setGrade(grade);
    }

    public String getStudentId() {
        return studentId;
    }

    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getMajor() {
        return major;
    }

    public void setMajor(String major) {
        this.major = major;
    }

    public int getGrade() {
        return grade;
    }

    // 1~4가 아니면 예외를 던진다. 이때 기존 학년 값은 바뀌지 않는다.
    // final: 생성자에서 호출하므로 자식 클래스가 검사를 바꾸지 못하게 한다.
    public final void setGrade(int grade) throws InvalidGradeException {
        if (grade < 1 || grade > 4) {
            throw new InvalidGradeException("학년은 1~4 사이의 값이어야 합니다.");
        }
        this.grade = grade;
    }
}
