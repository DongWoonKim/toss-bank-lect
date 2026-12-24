
// * 다차원 배열

// 2차원 배열
// 타입[][] 변수이름

import java.util.Random;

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

    public static void exam2() {

        int[][] scores = { {1, 2}, {3, 4} };

        // 출력해주세요
        for ( int i = 0; i < scores.length; i++ ) {
            for ( int j = 0; j < scores[i].length; j++ ) {
                System.out.println(scores[i][j]);
            }
        }

    }

    // 가변 배열
    // 2차원 이상의 다차원 배열을 생성할 때 전체 배열 차수 중 마지막 차수의 길이를 지정하지 않고,
    // 추후에 각기 다른 길이의 배열을 생성함으로써 고정된 형태가 아닌 보다 유동적인 가변 배열을 구성할 수 있다.
    public static void exam4() {

        int[][] scores = new int[2][];

        scores[0] = new int[] {1, 2};
        scores[1] = new int[3];

        scores[1][0] = 3;
        scores[1][1] = 4;
        scores[1][2] = 5;

        for ( int i = 0; i < scores.length; i++ ) {
            for ( int j = 0; j < scores[i].length; j++ ) {
                System.out.println(scores[i][j]);
            }
        }

    }

    // 3차원 배열
    public static void exam5() {
        int[][][] scores = new int[2][2][2];
        int[][][] scores2 = new int[2][2][];
    }

    // 5 * 5 판을 만들고, '0'으로 채워주세요.
    public static char[][] makeBoard() {

        char[][] board = new char[5][5];

        for ( int row = 0; row < board.length; row++ ) {
            for ( int col = 0; col < board[row].length; col++ ) {
                board[row][col] = 'O';
            }
        }

        return board;
    }

    // 판 출력
    public static void printBoard(char[][] board) {

        for ( int row = 0; row < board.length; row++ ) {
            for ( int col = 0; col < board[row].length; col++ ) {
                System.out.print(board[row][col] + " ");
            }
            System.out.println();
        }

    }

    public static void exam6() {

        char[][] board = makeBoard();
        printBoard(board);

    }

    // * 가로줄을 'X'
    // 2행의 가로줄을 모두 'X'가 나오도록 해주세요
    public static void exam7() {

        char[][] board = makeBoard();

        int row = 2;
        for ( int col = 0; col < board[row].length; col++ ) {
            board[row][col] = 'X';
        }

        printBoard(board);
    }

    // * 세로줄
    // 2번 열을 'X'로 바꿔주세요.
    public static void exam8() {

        char[][] board = makeBoard();

        int col = 2;
        for ( int row = 0; row < board.length; row++ ) {
            board[row][col] = 'X';
        }

        printBoard(board);
    }

    // * 대각선 (좌상 -> 우하) \
    // 대각선을 'X'자로 표기해주세요.
    // [0][0], [1][1], [2][2],..[4][4] -> [i][i]
    public static void exam9() {

        char[][] board = makeBoard();

        for ( int i = 0; i < board.length; i++ ) {
            board[i][i] = 'X';
        }

        printBoard(board);

    }

    // * 반대 대각선 (좌하 -> 우상)  /
    //[0][4], [1][3], [2][2], ... -> [i][(길이 - 1) - i]
    public static void exam10() {

        char[][] board = makeBoard();

        for ( int i = 0; i < board.length; i++ ) {
            board[i][(board.length - 1) - i] = 'X';
        }

        printBoard(board);
    }

    // * X자 : 대각선 두 개를 한 반복문에서 같이 표시
    public static void exam11() {

        char[][] board = makeBoard();

        for ( int i = 0; i < board.length; i++ ) {
            board[i][i] = 'X';
            board[i][(board.length - 1) - i] = 'X';
        }

        printBoard(board);
    }
    //=====
    // * 셔플 : 판의 숫자를 랜덤하게 섞기

    public static void exam12() {
        int[][] board = new int[5][5];

        // 1. 1~25를 순서대로 채운다.
        // 1 2 3 4 5
        // ...
        // 21 22 23 24 25
        int num = 1;
        for ( int i = 0; i < board.length; i++ ) {
            for ( int j = 0; j < board[i].length; j++ ) {
                board[i][j] = num;
                num++;
            }
        }

        // 2. 섞기 : 지금 칸 [i][j] <-> 랜덤하게 [r][c]
        // Random rand = new Random();
        // rand.nextInt() => 0~4까지의 숫자가 랜덤 => 랜덤의 행, 열의 갑을 얻는다.
        // 스왑(swap) 사용
        Random rand = new Random();
        for ( int i = 0; i < board.length; i++ ) {
            for ( int j = 0; j < board[i].length; j++ ) {

                int r = rand.nextInt(board.length);
                int c = rand.nextInt(board[i].length);

                int temp = board[i][j];
                board[i][j] = board[r][c];
                board[r][c] = temp;
            }
        }

        // 3. 출력
        for ( int i = 0; i < board.length; i++ ) {
            for ( int j = 0; j < board[i].length; j++ ) {
                System.out.printf("%3d", board[i][j]);
            }
            System.out.println();
        }

    }

    static void main(String[] args) {
        exam12();
    }
}
