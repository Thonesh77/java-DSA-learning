public class linearSearchrecursion   {
 public static void main(String [] args){
     int[] arr  = {0,1,2,3,4,5,5,6,7,8,9,10};
     System.out.println(linearSearch(arr,5,0));
 }
 static int   linearSearch(int[] arr,int target , int index){

     if (index == target){
         return index;
     }
     return  linearSearch(arr, target, index+1);
 }
}
