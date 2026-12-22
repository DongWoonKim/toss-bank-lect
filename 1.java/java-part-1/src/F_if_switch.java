
// * 조건문
// 조건식의 연산결과에 따라 실행할 문장이 달라져서 프로그램의 실행흐름을 바꿀 수 있다.

public class F_if_switch {

    // if문
    // if (조건식 참) {
    //   실행
    // }
    public static void exam1() {

        int score = 90;

        if (score >= 90) {
            // 조건식 참일 때 수행할 내용
            System.out.println("A학점입니다.");
        }

    }

    static void main(String[] args) {
        exam1();
    }
}
