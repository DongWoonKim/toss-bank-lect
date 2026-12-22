
// * 반복문
// 어떤 작업이 반복적으로 수행되도록 할 때 사용된다.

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

    static void main(String[] args) {
        exam1();
    }
}
