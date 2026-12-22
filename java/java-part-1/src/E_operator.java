// 연산자
/*
    1. 산술 연산자 (+, -, *, /, %)
    2. 단항 연산자 (++, --)
    3. 비교 연산자 (<, >, <=, >=, ==, !=)
    4. 대입 연산자 (=)
    5. 기타 (?, :(삼항 연산자), 복합대입연산자)
 */

public class E_operator {

    // 산술 연산자
    public static void exam1() {
        int a = 10;
        int b = 4;

        System.out.printf("%d + %d = %d\n", a, b, a+b);
        System.out.printf("%d - %d = %d\n", a, b, a-b);
        System.out.printf("%d * %d = %d\n", a, b, a*b);
        System.out.printf("%d / %d = %f\n", a, b, (float) a/b);
        // 나머지 연산자를 출력하기 위해서는, %%를 사용해야 함.
        // 단일 %는 format 지정자로 인식이 안되어있음
        System.out.printf("%d %% %d = %f\n", a, b, (float) a%b);
    }

    public static void main(String[] args) {

        exam1();









    }
}