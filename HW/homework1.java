import java.util.Random;
import java.util.Scanner;

public class homework1 {
    public static void main(String[] args) {
        // 1. 정답 정하기
        Random rand = new Random();
        int answer = rand.nextInt(100) + 1;

        // 2. 숫자 입력
        Scanner sc = new Scanner(System.in);
        int count = 0;

        // 3 ~ 4. 힌트 주기
        while (true) {
            count++;
            System.out.println("1부터 100 사이의 수를 제시해주세요. ");

            // try-catch로 int인지 아닌지 판단하기
            String guess = sc.nextLine();
            try {
                int guessNum = Integer.parseInt(guess);
                if (!(1 <= guessNum && guessNum <= 100)) {
                    System.out.println("1부터 100 사이로 입력해 주세요.");
                    continue;
                }
                if (answer > guessNum) {
                    System.out.println("UP! 더 큰 수입니다.");
                } else if (answer < guessNum) {
                    System.out.println("Down! 더 작은 수입니다.");
                } else {
                    System.out.println("정답입니다!");
                    break;
                }
            } catch (NumberFormatException e) {
                System.out.println("입력된 값이 숫자가 아닙니다.");
            }
        }
        // 5. 시도 횟수
        System.out.println(count + "번 만에 맞췄어요.");
    }
}