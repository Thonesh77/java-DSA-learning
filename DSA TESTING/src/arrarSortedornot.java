import java.util.Arrays;
import java.util.Scanner;

public class arrarSortedornot {
    public static void main(String[] args) {
  int[] arr = {1, 2, 3, 4, 5, 6,7,8,9};
  System.out.println(arrarSorted(arr,0));
    }
    static boolean arrarSorted(int[] arr,int index) {
        //base
        if (index == arr.length-1){
            return true;
        }
        return  arr[index] < arr[index+1] &&  arrarSorted(arr,index+1);
    }
}

