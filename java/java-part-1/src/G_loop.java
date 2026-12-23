
// 반복문
// 어떤 작업이 반복적으로 수행되도록 할 때 사용된다.


public class G_loop {
/*
    /* for문
        for (초기값; 조건식; 증감식) {
            // 조건식이 참일 때 수행될 문장들을 적는다.
        }
     */
    public static void exam1() {
        for (int i = 0; i < 10; i ++) {
            System.out.println("cnt : " + i);
        }
    }

    public static void exam2() {
        for (int i = 1; i < 10; i ++) {
            System.out.printf("2 * %d = %d\n", i, i*2);
        }
    }

    // 중첩
    public static void exam3() {
        for (int i = 1; i <= 3; i++) {
            System.out.println("i = " + i);
            for (int j = 3; j > 0; j--) {
                System.out.println("j = " + j);
            }
        }
    }

    // 구구단 : 2단 ~ 9단까지 출력
    public static void practice1() {

        System.out.println("=== 구구단 출력 ===");
        for (int i = 2; i < 10; i++) {
            System.out.println("=== " + i + "단 ===");
            for (int j = 1; j < 10; j++) {
                System.out.printf("%d * %d = %d\n", i, j, i * j);
            }
        }
    }

    // continue : 1 ~ 100까지 짝수만 출력
    public static void exam4() {

        for (int i = 1; i <= 100; i++) {
            if (i % 2 != 0) continue;


            System.out.println(i);
        }

    }

    // 홀수만 출력
    public static void practice2() {
        for (int i = 1; i <= 100; i++) {
            if (i % 2 != 1) continue;
            System.out.println(i);
        }
    }

    // break : 1 ~ 100까지 올라가다 30에서 멈춘다.
    public static void exam5() {
        for (int j = 1; j <= 100; j++) {
            if (j == 30) break;
            System.out.println(j);
        }
    }


    // 삼중루프
    public static void exam6() {
        for (int i = 0; i < 3; i++) {
            System.out.println("첫 번째 루프 : " + i);
            for (int j = 0; j < 3; j++) {
                System.out.println("두 번째 루프 : " + j);
                for (int k = 0; k < 3; k++) {
                    System.out.println("세 번째 루프 : " + k);
                }
            }
        }
    }

    // 변형
    public static void exam7() {

        int i = 0;
        /*
        for (; i < 3; i++) {
            System.out.println(i);
        }
        */
        for (; i < 3; ) {
            System.out.println(i++);
        }

    }

    public static void exam8() {

        int i = 0;
        for (; ; ) {
            if (i > 10) break;
            System.out.println(++i);
        }
    }

    // 무한루프
    public static void exam9() {

        int i = 0;
        for (; true; ) {
            System.out.println(i++);
        }

    }

    public static void exam10() {
        for (int i = 9; i >= 0; i--) {
            System.out.println(i);
        }
    }

    // 구구단 역순배열
    public static void practice3() {
        for (int i = 9; i >= 1; i--) {
            System.out.printf("=== %d단 ===\n", i);
            for (int j = 9; j >= 1; j--) {
                System.out.printf("%d * %d = %d\n", i, j, i * j);
            }
        }
    }

    // while
    /*
        while (조건식) {
        // 조건식의 연산결과가 참인 동안, 반복될 문장을 적는다.
        // 증감식
        }
     */

    public static void exam11() {
        int cnt = 0;
        while (cnt <= 10) {
            System.out.println("cnt = " + cnt);
            cnt++;
        }
    }

    // while문으로 2단 출력
    public static void practice4() {
        int i = 1;
        while (i < 10) {
            System.out.printf("2 * %d = %d\n", i, 2 * i);
            i++;
        }
    }

    // 구구단 전체 출력
    public static void practice5() {
        int i = 2;
        while (i < 10) {
            int j = 1;
            System.out.printf("=== %d단 ===\n", i);
            while (j < 10) {
                System.out.printf("%d * %d = %d\n", i, j, i * j);
                j++;
            }
            i++;
        }
    }


    public static void main(String[] args) {
        practice5();
    }
}

