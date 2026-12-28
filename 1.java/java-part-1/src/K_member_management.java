import java.util.Scanner;

public class K_member_management {

    // 전역변수
    static int totalCnt = 0;

    public static int printPricePlan() {

        Scanner sc = new Scanner(System.in);
        System.out.println("[요금제를 선택하세요]");
        System.out.println("[1]Lite : 10명 [2]Basic : 20명 [3]Premium : 30명");

        return sc.nextInt();
    }

    public static int printMenu() {
        Scanner sc = new Scanner(System.in);

        System.out.println("[수행할 업무를 선택하세요 - 현재 회원수 : 0/20]");
        System.out.println("[1]회원추가 [2]회원조회(메일) [3]회원조회(이름)");
        System.out.println("[4]회원전체조회 [5]회원정보 수정 [6]회원삭제");
        System.out.println("[7]프로그램 종료");

        return sc.nextInt();
    }

    // 회원추가
    public static void addMember(String[][] members) {

    }

    // 회원전체 조회
    public static void selectAll(String[][] members) {

    }

    static void main(String[] args) {

        // 1. 요금제 선택 -> 그에 맞는 2차원 배열의(요금제에 따른 행 3열) 저장소가 생긴다(database)
        // 이름, 이메일, 연락처
        int pricePlan = printPricePlan();
        totalCnt = pricePlan * 10;
        // database
        String[][] members = new String[totalCnt][3];
        System.out.println(totalCnt);

        // 2. 7번누르면 종료된다.
        // 이용해주셔서 감사합니다.
        while (true) {
            int menu = printMenu();
            System.out.println(menu);
            switch (menu) {
                case 1:
                    break;
                case 4:
                    break;
                case 7:
                    System.out.println("이용해주셔서 감사합니다.");
                    return;
                default:
                    System.out.println("잘 못 눌렀습니다.");
            }
        }
    }
}
