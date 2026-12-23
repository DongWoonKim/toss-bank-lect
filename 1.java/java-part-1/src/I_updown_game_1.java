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

        while (true) {
            System.out.println("입력 > ");

            // (선택) 숫자가 아닌 입력 막기
            if ( !sc.hasNextInt() ) {
                System.out.println("숫자만 입력해 주세요.");
                // 잘 못된 입력이 버퍼에 그대로 남아있기 때문에 next()로 꺼내서 버린다.
                sc.next();
                continue;
            }

            int guess = sc.nextInt();

            // (선택) 범위 확인
            if ( guess < 1 || guess > 100 ) {
                System.out.println("1~100 사이로 입력해주세요.");
                continue;
            }

            count++;
            if ( guess == answer ) {
                System.out.println("정답입니다!" + count + "번 만에 맞혔습니다.");
                return;
            } else if (guess < answer) {
                System.out.println("UP! 더 큰 수 입니다.");
            } else {
                System.out.println("DOWN! 더 작은 수 입니다.");
            }

        }

    }
}
