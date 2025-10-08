import java.util.Arrays;
import java.util.Scanner;

public class Lesson16 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
//        int num;
//
//        do {
//            num = sc.nextInt();
//            System.out.println(num);
//        } while (num != 0);


//        Массивы

//        int mark1 = 5;
//        int mark2 = 5;
//        int mark3 = 5;
//        int mark4 = 5;
//        int mark5 = 5;
//        int mark6 = 5;
//        int mark7 = 5;
//        1 способ
//        int[] marks = {5, 4, 3, 5, 4, 3, 5};
//
//        System.out.println(marks[0]);
//        System.out.println(marks[1]);
//        System.out.println(marks[2]);
//        System.out.println(marks[3]);
//        System.out.println(marks[4]);
//        System.out.println(marks[5]);
//        System.out.println(marks[6]);
//        System.out.println(marks[7]);

//        int[] array = new int[10];
//        double[] doubles = new double[10];
//        boolean[] booleans = new boolean[10];
//        char[] chars = new char[10];
//        String[] lines = new String[10]; // null

//        System.out.println();

//        int size = sc.nextInt();
//        int[] arr = new int[size];
//
//        for (int i = 0; i < size; i++) {
//            arr[i] = sc.nextInt();
//        }
//        int sum = 0;
//        for (int i = 0; i < size; i++) {
//            sum += arr[i];
//        }

//
//        arr[0] = sc.nextInt();
//        arr[1] = sc.nextInt();
//        arr[2] = sc.nextInt();
//        arr[3] = sc.nextInt();


//        Arrays.sort(arr);
//        Arrays.sort(new int[]{1, 2, 3, 4, 5});

        int n = sc.nextInt();
        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        for (int i = 0; i < n; i++) {
            if (arr[i] % 2 == 0){
                System.out.print(arr[i] + " ");
            }
        }

    }
}
