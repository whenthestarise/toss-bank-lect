import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // 1. 정답 수
        Random rand = new Random();
        int answer = rand.nextInt(100) + 1;

        // 2. 사용자가 수를 맞춤
        Scanner sc = new Scanner(System.in);

        // 3. count = 0으로 set
        int count = 0;

        // 4. 수 판독
        while (true) {
            count++;
            System.out.println("1부터 100 사이의 수를 제시해주세요. ");
            int guess = sc.nextInt();
            if (guess < 1 || guess > 100) {
                System.out.println("범위를 벗어났어요.");
                continue;
            }
            if (answer > guess) {
                System.out.println("UP! 더 큰 수입니다.");
            } else if (answer < guess) {
                System.out.println("Down! 더 작은 수입니다.");
            } else {
                System.out.println("정답입니다!");
                break;
            }
        }
        System.out.println(count + "번 만에 맞췄습니다.");
    }
}

