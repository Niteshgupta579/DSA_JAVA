package Array;

public class MaximumNumber {
    public static void main(String[] args) {
       int [] arr = {-6,6,56,678,1024,2456,123};
       int max = arr[0];
       for(int i=0;i<arr.length;i++){
           if(arr[i]>max){
               max= arr[i];
           }

       }
        System.out.println(max);
    }
}
