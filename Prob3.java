import java.util.Scanner;

public class Prob3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter no of array: ");
        int no = sc.nextInt();
        System.out.println("enter array element: ");
        int[] arr = new int[no];
        for(int i = 0 ; i < no ; i++){
            arr[i] = sc.nextInt();
        }

        int smallest = arr[0] ,largest = arr[0] ,sSmallest = -1 , sLargest = -1;

        for(int i = 0 ; i < no ; i++){
            if(arr[i] < smallest){
               sSmallest = smallest;
                smallest = arr[i];
            }else if(arr[i] < sSmallest && arr[i] != smallest){
                sSmallest = arr[i];
            }

            if(arr[i] > largest){
                sLargest = largest;
                largest = arr[i];
            }else if(arr[i] < largest && arr[i] >= sLargest) {
                sLargest = arr[i];
            }
        }

        System.out.println("second largest = "+ sLargest);
        System.out.println("second smallest = "+ sSmallest);
        System.out.println("largest = "+ largest);
        System.out.println("smallest = "+ smallest);
       
    }
}
