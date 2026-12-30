package mylab.student.exception;

// 학년이 1~4 범위를 벗어났을 때 발생하는 예외.
// Exception을 상속한 checked 예외라서 호출하는 쪽이 반드시 처리해야 한다.
public class InvalidGradeException extends Exception {
    // 오류 메시지를 부모 클래스에 넘겨 getMessage()로 꺼낼 수 있게 한다.
    public InvalidGradeException(String message) {
        super(message);
    }
}
