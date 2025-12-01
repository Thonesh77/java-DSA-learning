import java.util.ArrayList;

public class insideArraylistrecursion {

    public static void main(String[] args) {
        int[] arr = {1,2,3,3};
        System.out.println(insideArraylistrecursion(arr, 3, 0));
    }

    static ArrayList<Integer> insideArraylistrecursion(int[] arr, int target, int index) {   // arraylist is a return type

        // Base case: return empty list at end
        if (index == arr.length) {
            return new ArrayList<>();
        }

        // Recursive call
        ArrayList<Integer> list = insideArraylistrecursion(arr, target, index + 1); // this is for indexrecursive call like again and agian calling by itslef and increse the index value + 1 travers throught the full array list in trevarse any element
           System.out.println("list content"+ list);
        // Add current index if it matches , if any of the element indedx value is matced to the target value that will be stored to that list for each seprate function
        if (arr[index] == target) {
            list.add(0, index);  // add at front so order is correct , here the recursion removing the function call in the stack now the ans
        }
        return list;
    }
}
