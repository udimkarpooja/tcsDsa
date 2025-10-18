import java.util.Scanner;

public class Prob4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter no of array: ");
        int no = sc.nextInt();
        System.out.println("enter array element: ");
        int[] arr = new int[no];
        for(int i = 0 ; i < no ; i++){
            arr[i] = sc.nextInt();
        }

        int i = 0 , j = no-1;
        while (i <= j) {
            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
            i++;
            j--;
        }

        for(int k = 0 ; k < no ; k++){
           System.out.println(arr[k]);
        }
    }
}
