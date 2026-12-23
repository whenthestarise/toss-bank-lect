import java.util.Scanner;

public class homework2 {
    public static void main(String[] args) {
        // 1. 메뉴 출력
        System.out.println("============== 자판기 ==============");
        System.out.println("[1]콜라 : 500, [2]사이다 : 500, [3]환타 : 300, [4]물 : 200, [5]돈 넣기, [6]종료");
        System.out.println("현재 금액 : 0");
        System.out.println("====================================");

        // 2. 메뉴 선택
        System.out.println("원하는 메뉴를 선택하시오.");
        Scanner sc = new Scanner(System.in);
        int menuNum = sc.nextInt();
        System.out.println(menuNum);

        // 3. 돈 넣기
        System.out.println("돈을 넣으시오.");
        Scanner sc2 = new Scanner(System.in);
        int bill = sc2.nextInt();
        System.out.println(bill);

        while (menuNum != 6) {
            System.out.println("원하는 메뉴를 선택하시오.");
            Scanner sc3 = new Scanner(System.in);
            int menuNum2 = sc3.nextInt();
            System.out.println(menuNum);
            if (menuNum2 != 6) {
                switch (menuNum2) {
                    case 1:
                        System.out.printf("콜라가 나왔습니다. 현재 금액 : %d\n", bill - 500);
                        continue;
                    case 2:
                        System.out.printf("사이다가 나왔습니다. 현재 금액 : %d\n", bill - 500);
                        continue;
                    case 3:
                        System.out.printf("환타가 나왔습니다. 현재 금액 : %d\n", bill - 300);
                        continue;
                    case 4:
                        System.out.printf("물이 나왔습니다. 현재 금액 : %d\n", bill - 200);
                        continue;
                    case 5:
                        System.out.println("돈을 넣으시오.");
                        Scanner sc4 = new Scanner(System.in);
                        int addBill = sc4.nextInt();
                        bill += addBill;
                        continue;
                    default:
                        System.out.printf("잔돈 %d원이 반환되었습니다", bill);
                        break;
                }
            }
        }
    }
}