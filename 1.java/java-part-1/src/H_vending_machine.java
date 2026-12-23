import java.util.Scanner;

public class H_vending_machine {

    //[요구사항]
    // 돈 넣기
    // 메뉴 선택 시 -> 음료가 나온다, 돈이 차감된다.
    // 종료시 잔돈이 반환된다.
    static final int COKE = 500, CIDER = 500, FANTA = 300, WATER = 200;

    public static void printMenu(int totalMoney) {
        System.out.println("============ 자판기 ============");
        System.out.println("[1]콜라 : 500 [2]사이다 : 500 [3]환타 : 300 [4]물 : 200");
        System.out.println("[5]돈 넣기 [6]종료");
        System.out.println("현재 금액 : " + totalMoney + "원");
        System.out.println("===============================");
    }

    public static int getChoice() {
        Scanner sc = new Scanner(System.in);
        System.out.println("원하는 메뉴를 선택하세요.");

        return sc.nextInt();
    }

    public static int getMoney() {
        Scanner sc = new Scanner(System.in);
        System.out.println("돈을 넣으세요.");

        return sc.nextInt();
    }

    static void main(String[] args) {

        int totalMoney = 0;

        // 6번 누르면 종료.
        while (true) {
            printMenu( totalMoney );
            // 메뉴번호를 사용자로부터 받아주세요.
            int choice = getChoice();

            switch (choice) {
                case 1:
                    break;
                case 2:
                    break;
                case 3:
                    break;
                case 4:
                    break;
                case 5:
                    totalMoney += getMoney();
                    break;
                case 6:
                    System.out.println("\n잔돈 " + totalMoney + "원이 반환되었습니다.");
                    return;
                default:
                    System.out.println("잘 못 입력하셨습니다. 다시 입력해주세요.");
            }

        }


    }
}
