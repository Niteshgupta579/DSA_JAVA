package Array;

public class Minimumarray {
    public static void main(String[] args) {


        int[] arr = {-2,-3, 4,-67, 56, 456, 4567};
        int min = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] < min) {
                  min=arr[i];
            }

        }
        System.out.println(min);
    }
}
