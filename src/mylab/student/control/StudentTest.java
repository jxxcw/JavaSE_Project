package mylab.student.control;

import mylab.student.entity.Student;
import mylab.student.exception.InvalidGradeException;

// Student 클래스를 테스트하는 실행 클래스.
public class StudentTest {
    public static void main(String[] args) {
        try {
            // 정상 학년(3)으로 학생을 만들고 getter로 정보를 출력한다.
            Student student = new Student("2024001", "김민수", "컴퓨터공학", 3);
            System.out.println(student.getName() + " / " + student.getMajor() + " / "
                    + student.getGrade() + "학년");

            // 허용되지 않는 학년(5)으로 바꿔 예외를 일부러 발생시킨다.
            System.out.println("5학년으로 변경");
            student.setGrade(5);
        } catch (InvalidGradeException e) {
            // setGrade()가 던진 예외를 받아 오류 메시지를 출력한다.
            System.out.println(e.getMessage());
        }
    }
}
