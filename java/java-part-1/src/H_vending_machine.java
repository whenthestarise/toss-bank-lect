import java.util.Scanner;

public class H_vending_machine {
    /*
                 ==== [요구사항] ====
         1. 돈을 넣어야 한다.
         2. 메뉴를 선택 시, 음료가 나오고, 돈이 차감된다.
         3. 종료시 잔돈이 반환된다.
     */
    static final int COKE = 500, CIDER = 500, FANTA = 300, WATER = 200;

    public static void printMenu(int totalMoney) {
        System.out.println("========== 자판기 ==========");
        System.out.printf("[1] 콜라 : %d [2] 사이다 : %d [3] 환타 : %d [4] 물 : %d ", COKE, CIDER, FANTA, WATER);
        System.out.println("[5] 돈 넣기 [6] 종료");
        System.out.printf("현재 금액 : %d원\n", totalMoney);
        System.out.println("===========================");
    }

    public static int getChoice() {
        Scanner sc = new Scanner(System.in);
        System.out.println("원하는 메뉴를 선택하세요.");
        return sc.nextInt(); // 함수값 반환 or 함수 종료
    }

    public static int getMoney() {
        Scanner sc = new Scanner(System.in);
        System.out.println("돈을 넣어주세요.");
        return sc.nextInt();
    }

    public static int calcMoney(int totalMoney, final int price) {
        return totalMoney - price;
    }

    public static void calcMoneyException() {
        System.out.println("잔돈이 부족합니다.");
    }

    public static void main(String[] args) {

        int totalMoney = 0;

        // 6번 누르면 종료.
        while (true) {
            printMenu(totalMoney);

            int choice = getChoice();
            int result = -1;

            switch (choice) {
                case 1:
                    result = calcMoney(totalMoney, COKE);
                    if (result < 0) {
                        calcMoneyException();
                    } else {
                        totalMoney = result;
                        System.out.println("콜라가 나왔습니다.");
                    }
                    break;
                case 2:
                    result = calcMoney(totalMoney, CIDER);
                    if (result < 0) {
                        calcMoneyException();
                    } else {
                        totalMoney = result;
                        System.out.println("사이다가 나왔습니다.");
                    }
                    break;
                case 3:
                    result = calcMoney(totalMoney, FANTA);
                    if (result < 0) {
                        calcMoneyException();
                    } else {
                        totalMoney = result;
                        System.out.println("환타가 나왔습니다.");
                    }
                    break;
                case 4:
                    result = calcMoney(totalMoney, WATER);
                    if (result < 0) {
                        calcMoneyException();
                    } else {
                        totalMoney = result;
                        System.out.println("물이 나왔습니다.");
                    }
                    break;
                case 5:
                    totalMoney += getMoney();
                    System.out.printf("현재 잔액은 %d원입니다.\n", totalMoney);
                    break;
                case 6:
                    System.out.printf("\n잔돈 %d원이 반환되었습니다.", totalMoney);
                    return;
                default:
                    System.out.println("잘못 입력하셨습니다. 다시 입력해 주세요.");
            }
        }
    }
}
