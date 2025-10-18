import java.util.Scanner;

public class findSmallest {
    public static void main(String[] args) {
        Scanner sc  = new Scanner(System.in);
        int[] array = {2,6,6,4,8,0};

        int mini = array[0];
        for(int i = 1 ; i < array.length ; i++){
            if(array[i] < mini){
                mini = array[i];
            }
        }

        System.out.println("the smallest element of the array is "+mini);
    }
}
