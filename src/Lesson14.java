import java.util.Scanner;

public class Lesson14 {
    public static void main(String[] args) {
//        int num = 1;
//        while (num <= 10) {
//            System.out.println(num++);
//        }

        int num1 = 123;
        while (num1 != 0) {
            if (num1 % 10 == 5) {

            }
            num1 /= 10;
        }


//        Прерывание цикла

//        Пользователь вводит числа пока не введет 0.
//        Необходимо остановить цикл, если мы наткнемся на 7

        Scanner sc = new Scanner(System.in);
        int number = sc.nextInt();
        boolean isPrime = true;
//        while (number != 0) {
//            System.out.println(number);
//            number = sc.nextInt();
//
//            if (number == 7){
//                break;
//            }
//        }


//        Пользователь вводит число. Узнать простое это число или нет

//        Пользователь вводит числа пока не введет 0.
//        Распечатать все числа кроме тех, которые делятся на 3

        int num = sc.nextInt();
        while (num != 0) {
            if (num % 3 == 0) {
                num = sc.nextInt();
                continue;
            }
            System.out.println(num);
            num = sc.nextInt();
        }


    }
}