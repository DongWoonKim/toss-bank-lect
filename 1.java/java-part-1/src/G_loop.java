
// * 반복문
// 어떤 작업이 반복적으로 수행되도록 할 때 사용된다.

import java.util.Scanner;

public class G_loop {

    /*
        * for문
        for ( 초기값; 조건식; 증감식 ) {
            // 조건식이 참일 때 수행될 문장들을 적는다.
        }
     */
    public static void exam1() {
        for ( int i = 0; i < 10; i++ ) {
            System.out.println("cnt : " + i);
        }
    }

    public static void exam2() {
        // 구구단 : 2단 -> 2 * 1 = 2
        for ( int i = 1; i <= 9; i++ ) {
            System.out.printf("2 * %d = %d\n", i, 2*i);
        }
    }

    // 중첩
    public static void exam3() {
        for ( int i = 1; i <= 3; i++ ) {
            System.out.println("i = " + i);
            for ( int j = 3; j > 0; j-- ) {
                System.out.println("j = " + j);
            }
        }
    }

    // 구구단 : 2단 ~ 9단까지를 출력
    public static void practice1() {

        System.out.println("=== 구구단 출력 ===");
        for ( int dan = 2; dan < 10; dan++ ) {
            System.out.println("=== " + dan + "단 ===");
            for ( int k = 1; k < 10; k++ ) {
                System.out.println( dan + " * " + k + " = " + (dan * k) );
            }
        }

    }

    // continue : 1 ~ 100까지 짝수만 출력
    public static void exam4() {

        for ( int i = 1; i <= 100; i++ ) {

            if ( i % 2 != 0 ) continue;

            System.out.println(i);
        }

    }

    // 홀수만출력
    public static void practice2() {
        for ( int i = 1; i <= 100; i++ ) {
            if ( i % 2 == 0 ) continue;
            System.out.println(i);
        }
    }

    // break : 1~100까지 올라가는데, 30에서 멈춘다.
    public static void exam5() {
        for ( int i = 1; i <= 100; i++ ) {

            if ( i == 30 ) {
                break;
            }

            System.out.println(i);
        }

        System.out.println("탈출한다.");
    }

    // 삼중루프
    public static void exam6() {

        for ( int i = 0; i < 3; i++ ) {
            System.out.println("첫 번째 루프 : " + i);
            for ( int j = 0; j < 3; j++ ) {
                System.out.println("두 번째 루프 : " + j);
                for ( int k = 0; k < 3; k++ ) {
                    System.out.println("두 번째 루프 : " + k);
                }
            }
        }

    }

    public static void exam7() {

        int i = 0;
        /*
        for ( ; i < 3; i++) {
            System.out.println(i);
        }
         */
        for ( ; i < 3;) {
            System.out.println(i++);
        }

    }

    public static void exam8() {

        int i = 0;
        for(;;) {
            if ( i > 10 ) break;
            System.out.println(++i);
        }

    }

    // 무한루프
    public static void exam9() {

        int i = 0;
        for (;true;) {
            System.out.println(i++);
        }

    }

    public static void exam10() {

        for ( int i = 9; i >= 0; i-- ) {
            System.out.println(i);
        }

    }

    // 구구단 9단부터 2단까지 출력해주세요
    public static void practice3() {

        for ( int dan = 9; dan > 1; dan-- ) {
            System.out.println("dan = " + dan);
            for ( int i = 9; i > 0; i-- ) {
                System.out.println(dan + " * " + i + " = " + (dan * i));
            }
        }

    }

    /*
        * while문
        // 초기값
        while ( 조건식 ) {
            // 조건식의 연산결과가 참(true)인 동안, 반복될 문장을 적는다.
            // 증감식
        }
     */
    public static void exam11() {
        int cnt = 0;
        while ( cnt <= 10 ) {
            System.out.println("cnt = " + cnt);
            cnt++;
        }
    }

    public static void practice4() {
        System.out.println("구구단 2단 출력");
        int i = 1;
        while ( i < 10 ) {
            System.out.println("2 * " + i + " = " + (2 * i));
            i++;
        }

    }

    // while중첩 : 구구단 전체 출력
    public static void practice5() {

        int dan = 2;
        while ( dan < 10 ) {
            System.out.println("[" + dan + "]");
            int i = 1;
            while ( i < 10 ) {
                System.out.println(dan + " * " + i + " = " + (dan * i));
                i++;
            }
            dan++;
        }

    }

    public static void exam12() {
        int i = 3;
        while ( true ) {
             if ( i == 0 ) break;
            System.out.println(i--);
        }
    }

    public static void exam13() {

        int i = 10;
        while ( --i > 0 ) {
            System.out.println(i);
        }
        System.out.println("====");
        i = 10;
        while ( i-- > 0 ) {
            System.out.println(i);
        }

    }

    // 무한루프 : while ( true )
    // 사용자로부터 정수값을 입력받아 합계를 내도록 구현하세요.
    // ex) 사용자 : 10 입력 -> 10 + 9 + ... + 2 + 1 = 55
    // 결과 : 55 -> 출력
    // 다시 사용자 정수값을 입력받아 합계를 낸다.
    // 사용자가 0을 입력하면 종료한다.
    public static void practice6() {

        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.println("합을 구할 정수를 입력해주세요.(종료 : 0)");
            int num = sc.nextInt();

            // 0을 누르면 탈출
            if ( num == 0 ) break;

            int sum = 0;
            for ( int i = 1; i <= num; i++ ) {
                sum += i; // sum = sum + i;
            }

            System.out.println("결과 : " + sum);
        }

        System.out.println("감사합니다.");
    }

    // 요구사항 : 원하는 구구단의 단을 입력하면 출력 -> 5단 ->5 * 1 = 5 ... 5 * 9 = 45
    // 0 을 입력하면 종료
    public static void practice7() {

        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.println("원하는 구구단의 단을 입력하세요.(종료 : 0)");
            int dan = sc.nextInt();

            // 0을 누르면 탈출
            if ( dan == 0 ) break;

            for ( int i = 1; i < 10; i++ ) {
                System.out.println( dan + " * " + i + " = " + (dan * i) );
            }

        }

    }

    // 짝수인 경우만 출력
    // 1~10까지(while문 사용)
    public static void practice8() {
        int i = 1;
        while ( i <= 10 ) {
            if ( i % 2 == 0 ) {
                System.out.println(i);
            }
            i++;
        }
    }

    // * do-while : 최소한 한번은 수행될 것을 보장한다.
    /*
            do {
                // 조건식의 연산결과가 참일 때 수행될 문장들을 적는다.
            } while (조건식)
     */
    public static void exam14() {

        int i = 0;
        while ( i != 0 ) {
            System.out.println("while문입니다.");
        }

        do {
            System.out.println("do-while문입니다.");
        } while (i != 0);

    }

    static void main(String[] args) {
        exam14();
    }
}
