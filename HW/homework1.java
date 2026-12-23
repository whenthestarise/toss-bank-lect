import java.util.Random;
import java.util.Scanner;

public class homework1 {


    public static void main(String[] args) {

        Random rand = new Random();
        Scanner sc = new Scanner(System.in);

        int answer = rand.nextInt(100) + 1;
        int count = 0;

        System.out.println("숫자를 맞춰보세요! (1 ~ 100)");

        while (true) {

            System.out.println("입력 > ");

            // (선택) 숫자가 아닌 글자를 입력하더라도 프로그램이 죽지 않는가?
            if (!sc.hasNextInt()) {
                System.out.println("숫자만 입력할 수 있습니다.");
                sc.next();
                continue;
            }

            int guess = sc.nextInt();


            // (선택) 범위를 벗어난 숫자에 대한 가이드라인
            if (guess > 100 || guess < 1) {
                System.out.println("범위를 벗어났어요.");
                continue;
            }

            count++;

            if (answer == guess) {
                System.out.printf("정답입니다! %d번 만에 맞췄어요.", count);
                return;
            } else if (answer > guess) {
                System.out.println("UP! 더 큰 수입니다. ");
            } else {
                System.out.println("Down! 더 작은 수입니다.");
            }
        }
    }
}