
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

    // 단항 연산자
    public static void exam2() {
        // 증감 연산자 : 피연산자의 값을 1 증가시킨다.
        // i = i + 1; => i += 1;
        int i = 5;
        System.out.println("=== 증감 ===");
        System.out.println("전위형 : " + ++i);
        System.out.println(i);
        System.out.println("후위형 : " + i++);
        System.out.println(i);

        i = i + 1;
        i += 1;
        System.out.println("i = " + i);

        i = 5;
        System.out.println("=== 감소 ===");
        System.out.println("전위형 : " + --i);
        System.out.println(i);
        System.out.println("후위형 : " + i--);
        System.out.println(i);

        i = i - 1;
        i -= 1;
        System.out.println("i = " + i);

    }

    // 비교연산자
    public static void exam3() {
        System.out.printf("10 == 10.0f \t %b\n", 10 == 10.0f);
        System.out.printf("'0' == 0 \t %b\n", '0' == 0);
        System.out.printf("'A' == 65 \t %b\n", 'A' == 65);
        System.out.printf("'A' > 'B' \t %b\n", 'A' > 'B');
        System.out.printf("'A' + 1 != 'B' \t %b\n", 'A' + 1 != 'B');
    }

    // 문자열 비교
    public static void exam4() {

        String str1 = new String("Hello");
        String str2 = new String("Hello");
        System.out.println(str1 == str2);
        // &456(주소) -> Hello -> str1
        // &789(주소) -> Hello -> str2

        String str3 = "Hello";
        String str4 = "Hello";
        System.out.println(str3 == str4);
        // &123 -> Hello -> str3
        // &123 -> Hello -> str4

        // 두 문자열을 비교할 때는 비교 연산자 '==' 대신 equals()라는 메서드를 사용해야한다.
        System.out.println(str1.equals(str2));
    }

    // 논리 연산자
    // && : 그리고(AND) - 모두 true일 때, true
    // || : 또는(OR) - 둘 중 하나만 true여도 true
    // ! : 논리 부정 연산 - x가 true 일 때, !x는 false
    public static void exam5() {

        boolean a = true;
        boolean b = false;
        boolean c = true;

        System.out.println("a && b : " + (a && b));
        System.out.println("c && a : " + (c && a));
        System.out.println("a || b : " + (a || b));
        System.out.println("!a : " + !a);

    }

    static void main(String[] args) {
        exam5();
    }
}
