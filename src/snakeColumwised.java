public class snakeColumwised {
    public static void main(String[] args) {
        int[][] arr = {
                {2, 8, 3, 4, 7},
                {7, 2, 1, 6, 3},
                {3, 1, 8, 2, 6}
        };

        for (int j = 0; j < arr[0].length; j++) {

            if (j % 2 == 0) { // Top to Bottom
                for (int i = 0; i < arr.length; i++) {
                    System.out.print(arr[i][j] + " ");
                }
            } else { // Bottom to Top
                for (int i = arr.length - 1; i >= 0; i--) {
                    System.out.print(arr[i][j] + " ");
                }
            }

            System.out.println();
        }
    }
}
