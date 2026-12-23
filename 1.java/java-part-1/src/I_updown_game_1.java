import java.util.Random;
import java.util.Scanner;

public class I_updown_game_1 {

    // [요구사항]
    // 1~100 랜덤 정답을 정한다.
    // 입력값이 작으면 UP, 크면 DOWN, 같으면 같다.
    // 맞힐 때까지 반복하고, 시도 횟수를 알려준다.

    static void main(String[] args) {
        Random rand = new Random();
        Scanner sc = new Scanner(System.in);

        int answer = rand.nextInt(100) + 1;
        int count = 0; // 시도 횟수

        System.out.println("숫자를 맞혀보세요(1~100)");

    }
}
