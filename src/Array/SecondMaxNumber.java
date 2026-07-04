package Array;

public class SecondMaxNumber {
    public static void main(String[] args) {


        int[] arr = {23, 45, 67, 675, 567, 678};
        int max = Integer.MIN_VALUE;
        int secondMax = Integer.MIN_VALUE;
        for(int num: arr){
            if(num>max){
                secondMax =max;
                max =num;

            } else if (num> secondMax &&  num!=max) {
                secondMax =num;

            }
        }
        System.out.println(+secondMax);
    }
}