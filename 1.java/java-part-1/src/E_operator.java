
// * 연산자
// - 산술 연산자 : +, -, *, /, %
// - 단항 연산자 : ++, --
// - 비교 연산자 : <, >, <=, >=, ==, !=
// - 대입 연산자 : =
// - 기타 : ? :(삼항 연산자), 복합대입연산자

public class E_operator {

    // 산술 연산자
    public static void exam1() {
        int a = 10;
        int b = 4;

        System.out.printf("%d + %d = %d\n", a, b, a+b);
        System.out.printf("%d - %d = %d\n", a, b, a-b);
        System.out.printf("%d * %d = %d\n", a, b, a*b);
        System.out.printf("%d / %d = %d\n", a, b, a/b);
        // % 연산자를 출력하기 위해 %%를 사용해야한다.
        // 단일 %는 포맷 지정자로 인식이 안되기 때문
        System.out.printf("%d %% %d = %f\n", a, b, (float)a%b);
    }

    

    static void main(String[] args) {
        exam1();
    }
}
