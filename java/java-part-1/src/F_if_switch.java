// 조건문
/*
    조건문 : 조건식의 연산결과에 따라 실행할 문장이 달라져서 프로그램의 실행 흐름을 바꿀 수 있다.
 */


import java.util.Scanner;

public class F_if_switch {

    // if문
    public static void exam1() {

        int score = 90;

        if (score >= 90) {
            // 조건식 참일 때 수행할 내용
            System.out.println("A학점입니다.");
        }
    }

    // if - else 문
    public static void exam2() {

        int score = 9;

        if (score >= 90) {
            System.out.println("합격입니다.");
        } else {
            System.out.println("불합격입니다.");
        }

    }

    // if - else if - else
    public static void exam3() {
        System.out.println("점수를 입력하세요.");
        Scanner sc = new Scanner(System.in);
        int score = sc.nextInt();

        if (score > 90) {
            System.out.println("A학점입니다.");
        } else if (score >= 80) {
            System.out.println("B학점입니다.");
        } else if (score >= 70) {
            System.out.println("C학점입니다.");
        } else if (score >= 60) {
            System.out.println("D학점입니다.");
        } else {
            System.out.println("F학점입니다.");
        }
    }

    // 중첩 if
    public static void exam4() {
        System.out.println("점수를 입력하세요.");
        Scanner sc = new Scanner(System.in);
        int score = sc.nextInt();

        if (score > 90) {
            if (score >= 95) {
                System.out.println("A+ 학점입니다.");
            } else {
                System.out.println("A학점입니다.");
            }
        } else if (score >= 80) {
            System.out.println("B학점입니다.");
        } else if (score >= 70) {
            System.out.println("C학점입니다.");
        } else if (score >= 60) {
            System.out.println("D학점입니다.");
        } else {
            System.out.println("F학점입니다.");
        }
    }

    // switch-case
    /*
        -switch : 조건식 결과값은 결과값이 반드시 정수 혹은 문자열이어야 한다.
        -case : 정수, 상수만 가능하며, 중복되지 않아야 한다.
     */

    public static void exam5() {

        Scanner sc = new Scanner(System.in);
        System.out.println("음료수 번호를 누르세요.");
        System.out.println("[1]콜라 [2]사이다 [3]환타");
        int menuNum = sc.nextInt();

        switch (menuNum) {
            case 1:
                System.out.println("콜라가 나왔습니다.");
                break;
            case 2:
                System.out.println("사이다가 나왔습니다.");
                break;
            case 3:
                System.out.println("환타가 나왔습니다.");
                break;
            default:
                System.out.println("잘못 누르셨습니다.");
        }

    }

    // A학점 90점 이상, B학점 80점 이상, C학점 70점 이상, 그 외 F학점
    // 점수의 맞는 기능을 만들어주세요.

    public static char getGrade(int score) {
        // if문 사용
        // 점수를 학점으로 치환해준다.
        char grade = 'F';
        if (score >= 90) {
            grade = 'A';
        } else if (score >= 80) {
            grade = 'B';
        } else if (score >= 70) {
            grade = 'C';
        }

        return grade;
    }

    public static void prac1() {
        // 점수는 사용자한테 받는다
        // switch ~ case문 사용
        Scanner sc = new Scanner(System.in);
        System.out.println("점수를 입력해주세요.");
        int score = sc.nextInt();

        switch (getGrade(score)) {
            case 'A':
                System.out.println("축하합니다. 당신의 학점은 A입니다.");
                break;
            case 'B':
                System.out.println("당신의 학점은 B입니다.");
                break;
            case 'C':
                System.out.println("당신의 학점은 C입니다.");
                break;
            default:
                System.out.println("당신의 학점은 F입니다.");
        }

    }

    public static void exam6() {
        Scanner sc = new Scanner(System.in);
        System.out.println("1 ~ 12월 . 하나를 입력하세요.");
        int month = sc.nextInt();

        switch (month) {
            case 1:
            case 2:
            case 3:
                System.out.println("1분기입니다.");
                break;
            case 4:
            case 5:
            case 6:
                System.out.println("2분기입니다.");
                break;
            case 7:
            case 8:
            case 9:
                System.out.println("3분기입니다.");
                break;
            case 10:
            case 11:
            case 12:
                System.out.println("4분기입니다.");
                break;
        }
    }

    public static void main(String[] args) {
        exam1();
        exam2();
        exam3();
        exam4();
        exam5();
        exam6();
        prac1();
    }
}
