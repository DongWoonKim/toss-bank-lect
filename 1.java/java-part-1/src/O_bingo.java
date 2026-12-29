import java.util.Random;
import java.util.Scanner;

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

    public static void printBoard(int[][] board) {

        for ( int i = 0; i < SIZE; i++ ) {
            for ( int j = 0; j < SIZE; j++ ) {

                if ( board[i][j] == 0 ) {
                    System.out.print("   X");
                } else {
                    System.out.printf("%4d", board[i][j]);
                }

            }
            System.out.println();
        }

    }

    public static int countBingo(int[][] board) {

        int bingo = 0;

        // 카운팅 로직
        // 1. 가로
        for ( int i = 0; i < SIZE; i++ ) {
            // 열의 0을 카운팅
            int cnt = 0;
            for ( int j = 0; j < SIZE; j++ ) {
                if ( board[i][j] == 0 ) {
                    cnt++;
                }
            }
            if ( cnt == SIZE ) {
                bingo++;
            }
        }

        // 2. 세로
        for ( int j = 0; j < SIZE; j++ ) {
            // 행의 0을 카운팅
            int cnt = 0;
            for ( int i = 0; i < SIZE; i++ ) {
                if ( board[i][j] == 0 ) {
                    cnt++;
                }
            }
            if ( cnt == SIZE ) {
                bingo++;
            }
        }

        // 3. 대각선
        // 정방향 : [0][0], [1][1],..., ->[i][i]
        // 역방향 : [0][4], [1][3],..,  ->[i][(SIZE - 1) - i]
        int cnt1 = 0, cnt2 = 0;
        for ( int i = 0 ; i < SIZE; i++ ) {
            // 정방향
            if ( board[i][i] == 0  ) {
                cnt1++;
            }

            // 역방향
            if ( board[i][(SIZE - 1) - i] == 0 ) {
                cnt2++;
            }

        }

        if ( cnt1 == SIZE ) {
            bingo++;
        }

        if ( cnt2 == SIZE ) {
            bingo++;
        }

        return bingo;
    }

    public static int getNumber() {
        Scanner sc = new Scanner(System.in);
        System.out.println("번호를 입력하세요.");

        return sc.nextInt();
    }

    public static boolean markNumber( int[][] board, int num ) {

        for ( int i = 0; i < SIZE; i++ ) {
            for ( int j = 0; j < SIZE; j++ ) {
                if ( board[i][j] == num ) {
                    board[i][j] = 0;
                    return true;
                }
            }
        }

        return false;
    }

    static void main(String[] args) {

        // 1. 판을 채워주세요.
        // fillBoard함수에서 1~25까지 값을 셋팅해주세요.
        int[][] board = new int[SIZE][SIZE];
        fillBoard( board );
        shuffleBoard( board );

        int count = 0;

        while ( true ) {

            printBoard( board );
            int bingo = countBingo( board );
            System.out.println("현재 빙고 : " + bingo + "줄");

            if ( bingo >= GOAL ) {
                // 빙고 ~줄 완성! ~번만에 성공했습니다.
                System.out.println("빙고 " + bingo + "줄 완성!" + count + "번 만에 성공했습니다.");
                return;
            }

            int num = getNumber();
            if ( markNumber(board, num) ) {
                count++;
            } else {
                System.out.println("이미 지웠거나 없는 번호입니다.");
            }
            System.out.println();
        }


    }
}
