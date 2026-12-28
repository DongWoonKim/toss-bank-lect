import java.util.Scanner;

public class K_member_management {

    // 전역변수
    // 요금제
    static int totalCnt = 0;
    // 현재 회원수
    static int memberCnt = 0;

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

        // 1-1. 회원이 꽉찼을 때 -> 추가 x '회원이 꽉 찼습니다.'를 사용자한테 안내
        if ( memberCnt >= totalCnt ) {
            System.out.println("회원이 꽉 찼습니다.");
            return;
        }

        Scanner sc = new Scanner(System.in);
        System.out.println("이름을 입력해주세요.");
        String name = sc.nextLine();
        System.out.println("이메일을 입력해주세요.");
        String email = sc.nextLine();
        System.out.println("연락처를 입력해주세요.");
        String phone = sc.nextLine();

        // 저장
        members[memberCnt][0] = name;
        members[memberCnt][1] = email;
        members[memberCnt][2] = phone;

    }

    // 회원전체 조회
    public static void selectAll(String[][] members) {
        for (int i = 0; i < members.length; i++) {
            System.out.printf("[이름] %s, [메일] %s, [연락처] %s \n", members[i][0], members[i][1], members[i][2]);
        }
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
