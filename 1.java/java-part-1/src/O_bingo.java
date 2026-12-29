import java.util.Random;

public class O_bingo {

    // [요구사항]
    // 5*5 판에 / 1~25를 중복 없이 / 랜덤으로 채운다.
    // 번호를 입력하면 판에서 지운다.
    // 가로, 세로, 대각선 빙고를 세고 3줄이 되면 승리

    static final int SIZE = 5;
    static final int GOAL = 3;

    public static void fillBoard(int[][] board) {
        int num = 1;

        for ( int i = 0; i < SIZE; i++ ) {
            for ( int j = 0; j < SIZE; j++ ) {
                board[i][j] = num;
                num++;
            }
        }

    }

    public static void shuffleBoard(int[][] board) {

        Random rand = new Random();
        for ( int k = 0; k < 100; k++ ) {

            int r1 = rand.nextInt(SIZE);
            int c1 = rand.nextInt(SIZE);
            int r2 = rand.nextInt(SIZE);
            int c2 = rand.nextInt(SIZE);

            int temp = board[r1][c1];
            board[r1][c1] = board[r2][c2];
            board[r2][c2] = temp;
        }

    }

    static void main(String[] args) {

        // 1. 판을 채워주세요.
        // fillBoard함수에서 1~25까지 값을 셋팅해주세요.
        int[][] board = new int[SIZE][SIZE];
        fillBoard( board );
        shuffleBoard( board );


    }
}
