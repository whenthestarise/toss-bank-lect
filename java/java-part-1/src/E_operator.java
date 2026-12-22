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

    // 단항 연산자
    public static void exam2() {
        // 증강 연산자 : 피연산자의 값을 1 증가시킨다.
        // i = i + 1 -> i += 1
        int i = 5;
        System.out.println("=== 증감 ===");
        System.out.println("전위형 : " + ++i);
        System.out.println(i);
        System.out.println("후위형 : " + i++);
        System.out.println(i);

        i = i + 1;
        System.out.println("i = " + i);
        i += 1;
        System.out.println("i = " + i);

        int j = 5;
        System.out.println("=== 증감 ===");
        System.out.println("전위형 : " + --j);
        System.out.println(j);
        System.out.println("후위형 : " + j--);
        System.out.println(j);

        j = j - 1;
        System.out.println("j = " + j);
        j -= 1;
        System.out.println("j = " + j);
    }

    // 비교연산자
    public static void exam3() {
        System.out.printf("10 == 10.0f \t %b\n", 10 == 10.0f);
        System.out.printf("'0' == 0 \t %b\n", '0' == 0);
        System.out.printf("'A' == 65 \t %b\n", 'A' == 65); // ASCII
        System.out.printf("'A' > 'B' \t %b\n", 'A' > 'B');
        System.out.printf("'A' + 1 != 'B' \t %b\n", 'A' + 1 != 'B');
    }

    // 문자열 비교
    public static void exam4() {

        String str1 = new String("Hello"); // &456 -> Hello -> str1
        String str2 = new String("Hello"); // &789 -> Hello -> str2
        System.out.println(str1 == str2); // 레퍼런스를 비교해서 다름(&456 != &789) -> false
        String str3 = "Hello"; // &123 -> Hello -> str3
        String str4 = "Hello"; // &123 -> Hello -> str4
        System.out.println(str3 == str4); // 레퍼런스를 비교해서 같음(&123 == &123) -> true

        // 두 문자열을 비교할 때는 비교 연산자 '==' 대신 equals()라는 메서드를 사용해야 한다.
        System.out.println(str1.equals(str2)); // equals로 값 비교
    }

    // 논리 연산자 (&&(and), ||(or), !(not))
    public static void exam5() {
        boolean a = true;
        boolean b = false;
        boolean c = true;

        System.out.println("a && b : " + (a && b));
        System.out.println("c && a : " + (c && a));
        System.out.println("c || a : " + (c || a));
        System.out.println("!a : " + !a);


    }

    public static void main(String[] args) {

        exam1();
        exam2();
        exam3();
        exam4();
        exam5();

    }
}