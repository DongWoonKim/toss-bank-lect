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

        // checkMail : 이미 기회원이면 "이미 존재하는 회원입니다."
        if ( checkMail(members, email) ) {
            System.out.println("이미 존재하는 회원입니다.");
            return;
        }

        // 저장
        members[memberCnt][0] = name;
        members[memberCnt][1] = email;
        members[memberCnt][2] = phone;

        memberCnt++;
    }

    public static boolean checkMail(String[][] members, String email) {

        // String str = "Hello";
        // null.equals(str); -> X(null은 equals를 쓸 수 없다)
        // "hello".equals(str);
        for ( int i = 0; i < members.length; i++ ) {
            if ( email.equals( members[i][1] ) ) return true;
        }

        return false;
    }

    // 회원전체 조회
    public static void selectAll(String[][] members) {
        for (int i = 0; i < memberCnt; i++) {
            System.out.printf("[이름] %s, [메일] %s, [연락처] %s \n", members[i][0], members[i][1], members[i][2]);
        }
    }

    public static void selectByEmail(String[][] members) {

        Scanner sc = new Scanner(System.in);
        System.out.println("[조회] 이메일을 입력해주세요.");
        String email = sc.nextLine();

        for ( int i = 0; i < members.length; i++ ) {
            if ( email.equals(members[i][1]) ) {
                System.out.printf("[이름] %s, [메일] %s, [연락처] %s \n", members[i][0], members[i][1], members[i][2]);
                return;
            }
        }

        System.out.println("찾으시는 회원이 없습니다.");
    }

    public static void selectByName(String[][] members) {

        Scanner sc = new Scanner(System.in);
        System.out.println("[조회] 이름을 입력해주세요.");
        String name = sc.nextLine();

        for ( int i = 0; i < members.length; i++ ) {
            if ( name.equals(members[i][0]) ) {
                System.out.printf("[이름] %s, [메일] %s, [연락처] %s \n", members[i][0], members[i][1], members[i][2]);
                return;
            }
        }

        System.out.println("찾으시는 회원이 없습니다.");
    }

    public static void updateMember(String[][] members) {

        // 이메일을 입력받는다. -> 수정 : 이름, 이메일, 연락처
        Scanner sc = new Scanner(System.in);
        System.out.println("[수정] 이메일을 입력해주세요.");
        String email = sc.nextLine();
        // 이메일 조회 -> 복습 : checkEmail로 통합시켜보기 -> getEmail -> getInfo 이름 or 이메일
        int idx = -1;
        for ( int i = 0 ; i < members.length; i++ ) {
            if ( email.equals(members[i][1]) ) {
                idx = i;
                break;
            }
        }

        if ( idx == -1 ) {
            System.out.println("찾으시는 회원이 없습니다.");
            return;
        }

        // 해당 정보를 찾았으면 그행의 값을 수정한다. -> 사용자한테 수정할 정보들을 받는다.
        System.out.println("변경할 이름을 입력하세요.");
        String newName = sc.nextLine();
        System.out.println("변경할 이메일을 입력하세요.");
        String newEmail = sc.nextLine();
        System.out.println("변경할 연락처를 입력하세요.");
        String newPhone = sc.nextLine();

        // 수정
        members[idx][0] = newName;
        members[idx][1] = newEmail;
        members[idx][2] = newPhone;

        System.out.println("수정이 완료되었습니다.");
    }

    public static void deleteMemberByEmail(String[][] members) {

        // 삭제할 데이터의 이메일을 찾아 삭제를 진행한다.
        // 이메일을 입력받는다. -> 수정 : 이름, 이메일, 연락처
        Scanner sc = new Scanner(System.in);
        System.out.println("[삭제] 이메일을 입력해주세요.");
        String email = sc.nextLine();
        // 이메일 조회 -> 복습 : checkEmail로 통합시켜보기 -> getEmail -> getInfo 이름 or 이메일
        int idx = -1;
        for ( int i = 0 ; i < members.length; i++ ) {
            if ( email.equals(members[i][1]) ) {
                idx = i;
                break;
            }
        }

        if ( idx == -1 ) {
            System.out.println("찾으시는 회원이 없습니다.");
            return;
        }

        // 해당하는 인덱스의 값들을 null로 초기화한다.
        // 값 땡기기
        // -> 1, 2, 3, 4, null, null, null
        // -> 1, X, 3, 4, null, null, null
        // -> 1, 3, 4, 4, null, null, null
        // -> 1, 3, 4, null, null, null, null
        for ( int i = idx; i < memberCnt-1; i++ ) {
            members[i][0] = members[i+1][0];
            members[i][1] = members[i+1][1];
            members[i][2] = members[i+1][2];
        }

        members[memberCnt - 1][0] = null;
        members[memberCnt - 1][1] = null;
        members[memberCnt - 1][2] = null;

        // 회원수 감소
        memberCnt--;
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
                    addMember(members);
                    break;
                case 2:
                    selectByEmail(members);
                    break;
                case 3:
                    selectByName(members);
                    break;
                case 4:
                    selectAll(members);
                    break;
                case 5:
                    updateMember(members);
                    break;
                case 6:
                    deleteMemberByEmail(members);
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
