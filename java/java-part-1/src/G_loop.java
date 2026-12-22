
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
        for (int i = 2; i < 10; i++) {
            for (int j = 1; j < 10; j++) {
                System.out.printf("%d * %d = %d\n", i, j, i*j);
            }
        }
    }

    public static void main(String[] args) {
        exam1();
        exam2();
        exam3();
        practice1();
    }
}

