import java.util.Scanner;

public class Lesson9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
//        char line = "Hello".charAt(0);
//        System.out.println(line.charAt(0));
//        String line1 = "Tello";
//        String line2 = "Tellooooooooooooooooooo";
//        System.out.println(line1.equals(line2));
//        System.out.println(line1.compareTo(line2));

//        int age = sc.nextInt();
//
//        if (age >= 18){
////            тело условного оператора
//            System.out.println("Вы взрослый");
//        }
//
//        boolean isAdult = age >= 18;
//
//        if (isAdult){
////            тело условного оператора
//            System.out.println("Вы взрослый");
//        }
//
//        boolean isUnderAge = age < 18;
//        if (!isUnderAge){
//            System.out.println("Вы взрослый");
//        }
////        Пользователь вводит число - кол-во рублей. Распечатать "Можешь купить пирожок", если рублей от 60

//        int age = sc.nextInt();
//        if (age >= 18) {
////            тело условного оператора
//            System.out.println("Вы взрослый");
//            System.out.println("Вы взрослый");
//        } else {
//            System.out.println("Вы не взрослый");
//            System.out.println("Вот и все");
//        }


//        if (age < 18){
//            System.out.println("Вы не взрослый");
//        }

        // Пользователь вводит цвет.
//        Красный - СТОЙ
//        ЖЕЛТЫЙ - ЖДИ
//        ЗЕЛЕНЫЙ - ИДИ
        String line = sc.nextLine();
        if (line.equals("Красный")) {
            System.out.println("СТОЙ");
        } else if (line.equals("Желтый")) {
            System.out.println("ЖДИ");
        } else if (line.equals("Зелёный") || line.equals("Зеленый")) {
            System.out.println("ИДИ");
        } else {
            System.out.println("Что-то не то");
        }
    }
}
