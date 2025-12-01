import java.util.ArrayList;

public class returnindexarraylist {


    public static void main(String[] args) {

        int[] arr = {1,2,3,4,5,5,6,7,8,9};
        ArrayList<Integer> list = new ArrayList<>();
        System.out.println(findallindex(arr,5 ,0, list));
    }

    static ArrayList<Integer> findallindex(int[] arr,int target ,int index,ArrayList<Integer>list){
        if (index == arr.length){
            return list;
        }
        if(arr[index] == target){
            list.add(index);
        }
       return  findallindex(arr,target,index+1,list);
    }

}
