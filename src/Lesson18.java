import java.util.Scanner;

public class Lesson18 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
//        int n = sc.nextInt();
//        int[] arr = new int[n];

//        for (int i = 0; i < n; i++) {
//            arr[i] = sc.nextInt();
//        }
//        int kate = sc.nextInt();
//        int position = 1;
//        for (int i = 0; i < n; i++) {
//            if (kate >= arr[i]){
//                position++;
//            } else {
//                break;
//            }
//        }
//        System.out.println(position);

//        int l = 4;
//        String[] arr = {"Anton", "Ярик", "Лиза", "Катя"};
//        for (int i = 0; i < arr.length; i++) {
//            System.out.println(arr[i]);
//        }
//
//        for (String name : arr) {
//            System.out.println(name);
//        }

        // литеральная форма

        int[] second = {2, 3, 4};
        int[][] arr = {
                {1, 2, 3, 4},
                {5, 6, 7, 8},
                {9, 10, 11, 12}
        };
        System.out.println(arr[1][1]);

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 4; j++) {
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }





        int[][] arr1 = new int[3][2];
//        arr1[0] = new int[4];


//        int[][] board = {
//                {' ', ' ', ' '},
//                {' ', ' ', ' '},
//                {' ', ' ', ' '}
//        };

    }
}
