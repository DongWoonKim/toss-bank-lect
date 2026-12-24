
// * 다차원 배열

// 2차원 배열
// 타입[][] 변수이름

public class J_array_2 {

    public static void exam1() {

        int[][] scores = new int[3][2];

        scores[0][0] = 10;
        scores[0][1] = 20;
        scores[1][0] = 10;
        scores[1][1] = 40;
        scores[2][0] = 50;
        scores[2][1] = 60;

        System.out.println(scores.length);
        System.out.println(scores[0].length);

        // 출력해주세요. - 중첩 반복문 사용
        for ( int i = 0; i < scores.length; i++ ) {
            for ( int j = 0; j < scores[i].length; j++ ) {
                System.out.println(scores[i][j]);
            }
        }

    }

    static void main(String[] args) {
        exam1();
    }
}
