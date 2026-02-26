package ARRAYS;

public class SecondLargest {
    public static void main(String[] args) {
        int[] arr1={3,5,1,7,7,6};
        int n=arr1.length;
        int slargest=secondLargest(arr1,n);
        System.out.println("secondlargest="+slargest);
    }
    static int secondLargest(int arr[],int n){
        int largest=arr[0];
        int slargets=-1;
        for(int i=0;i<n;i++){
            if(arr[i]>largest){
                slargets=largest;
                largest=arr[i];
            }
            else if(arr[i]<largest&& arr[i]>slargets){
                slargets=arr[i];
            }
        }
        return slargets;
    }
}
