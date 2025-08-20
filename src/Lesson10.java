import java.util.Scanner;

public class Lesson10 {
    public static void main(String[] args) {
//        int day = 1;
//        if (day == 1){
//            System.out.println("Понедельник");
//        }
//        if (day == 2){
//            System.out.println("Вторник");
//        }
//        if (day == 3){
//            System.out.println("Понедельник");
//        }
        Scanner sc = new Scanner(System.in);
//        String gender = sc.nextLine();
//        int age = sc.nextInt();
//        if (gender.equals("Женский")){
//            if (age >= 18){
//                System.out.println("Женщина");
//            } else {
//                System.out.println("Девочка");
//            }
//        } else {
//            if (age >= 18){
//                System.out.println("Мужчина");
//            } else {
//                System.out.println("Мальчик");
//            }
//        }


//        boolean hasCard = sc.nextBoolean();
//        boolean hasMoney = sc.nextBoolean();

//        if (hasCard && hasMoney){
//            System.out.println("Можем выдать");
//        } else if (!hasCard){
//            System.out.println("У вас нет карты");
//        } else {
//            System.out.println("У вас нет денег");
//        }

//        if (hasCard){
//            if (hasMoney) {
//                System.out.println("Можем выдать");
//            } else {
//                System.out.println("У вас нет денег");
//            }
//        } else {
//            System.out.println("У вас нет карты");
//        }

//        int t = sc.nextInt();
//        String res;
//        if (t > 20){
//           res = "Тепло";
//        } else {
//           res = "Холодно";
//        }

//        тернарный оператор
//        System.out.println(t > 20 ? "Тепло" : "Холодно");
//        String result = t > 20 ? "Тепло" : "Холодно";
//        String result2 = t < 15 ? "Холодно" : t < 30 ? "Тепло" : "Жарко";
//        int num = sc.nextInt();
//
//        int res = num > 0 ? 1 : num < 0 ? -1 : 0;


//        int day = 1;
//        if (day == 1) {
//            System.out.println("Понедельник");
//        } else if (day == 2) {
//            System.out.println("Вторник");
//        } else if (day == 3) {
//            System.out.println("Среда");
//        } else if (day == 2) {
//            System.out.println("Четверг");
//        }

//        Синтаксический сахар
//        switch ... case
//        int day = 3;
//        switch (day) {
//            case 1:
//                System.out.println("Понедельник");
//                break;
//            case 2:
//                System.out.println("Вторник");
//                break;
//            case 3:
//                System.out.println("Среда");
//                break;
//            case 4:
//                System.out.println("Четверг");
//                break;
//            case 5:
//                System.out.println("Пятница");
//                break;
//            default:
//                System.out.println("Некорректное число");
//        }

        int season = 1;
//        switch (season){
//            case 1, 2:
//                System.out.println("Холодно");
//            case 3,4:
//                System.out.println("Тепло");
//        }

//        switch (season){
//            case 1 -> {
//                System.out.println("Зима");
//                System.out.println("Холодно");
//            }
//            case 2 -> System.out.println("Весна");
//            case 3 -> System.out.println("Лето");
//            case 4 -> System.out.println("Осень");
//            default -> System.out.println("Некорретная");
//        }

        String line = switch (season){
            case 1 -> "Холодно";
            case 2 -> "Весна";
            case 3 -> "Лето";
            case 4 -> "Осень";
            default -> "Некорректная";
        };
    }
}
