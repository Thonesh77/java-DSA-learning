import java.util.*; // java util package
import java.util.Arrays; // java utill package
public class subsetLoop { // class name as subsetloop

    public static void main(String[] args) { //here is the main class every control is come upon that
        int[] array = { 1,2,2};  // givint the input
        Arrays.sort(array); // here we sort the  input values so the duplicates works corectly beacuse we sorted this
        System.out.println(Arrays.toString(array));  //here the sorted output
        List<List<Integer>> result = subsetLoop1(array); // usihg list gen result will set to the answer
        System.out.println(result);// result will be show here
    }

    public static List<List<Integer>> subsetLoop1(int[] array) {   // here the input pass as an arguments for the future calls
        List<List<Integer>> outer = new ArrayList<>(); // her we inisailzed the list
        outer.add(new ArrayList<>()); // start with empty subset  her we adding the  new subset

        int start = 0; // is used for the duplication finding purpose
        int end = 0;   // is alos used for duplication finding purpose

        for (int i = 0; i < array.length; i++) { // the loops throws till the length of the array {1,1,2};

            start = 0; // inside the loop a new start
            // if duplicate, start from end+1
            if (i > 0 && array[i] == array[i - 1]) { // here in the list of arraay have the {1,2,2} 1 0th index  ok 2 is 1st index  3 is the 2nd index now checking simpel by i = 2  curent value , (i-1) prevous elment in the araay is  2 so both value are teh same we find dupicated , so these case we want to sort the array before the calls we want it duplicate lements next to it
                start = end + 1; // if you found the duplicated area you need to set start = end+1;
            }

            end = outer.size() - 1;  // capture previous end before adding new sets

            int n = outer.size();   // use of this creating the space
            for (int j = start; j < n; j++) {  // inside the loop the vlues are passed {1,1,2}
                List<Integer> internal = new ArrayList<>(outer.get(j)); // getting the prevoius ans on it
                internal.add(array[i]); // adding the new ans in  the prevoious ans  like that
                outer.add(internal); // finally the all answers will be setted to the outer onject
            }
        }
        return outer; // finally return the router because is have  the all value of that
    }
}
