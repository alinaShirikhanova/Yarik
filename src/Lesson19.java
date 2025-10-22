public class Lesson19 {
    public static void main(String[] args) {
        int[][] arr = {
                {1, 2, 3, 4},
                {5, 6, 7, 8},
                {9, 10, 11, 12}
        };

        for (int j = 0; j < 4; j++) {
            for (int i = 0; i < 3; i++) {
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }

//        for (int i = 0; i < arr.length; i++) {
//            for (int j = 0; j < arr[i].length; j++) {
//                System.out.print(arr[i][j] + " ");
//            }
//            System.out.println();
//        }


    }
}
