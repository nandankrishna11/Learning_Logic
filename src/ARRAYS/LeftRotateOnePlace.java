package ARRAYS;

public class LeftRotateOnePlace {
    public static void main(String[] args) {
        int[] arr={4,8,2,4,7,1,3};
        int temp=arr[0];
        int n= arr.length;
        for(int i=1;i<n;i++){
            arr[i-1]=arr[i];
        }
        arr[n-1]=temp;
        for(int i=0;i<n;i++) {
            System.out.print(arr[i]+" ");
        }
    }
}
