public class stream {
    public static void main(String[] args) {
        System.out.println(skip2("jjapplekk"));   // returns result
                     // prints result
    }

    // returns a new string without 'a'
    static String skip2(String up) {
        if (up.isEmpty()) {
            return "";
        }


        if (up.startsWith("apple")) {
            return skip2(up.substring(5)); // skip 'a'
        } else {
            return up.charAt(0) + skip2(up.substring(1));
        }
    }

    // prints string without 'a' using an accumulator
    static void skip1(String p, String up) {
        if (up.isEmpty()) {
            System.out.println(p);
            return;
        }

        char ch = up.charAt(0);

        if (ch == 'a') {
            skip1(p, up.substring(1));        // skip 'a'
        } else {
            skip1(p + ch, up.substring(1));   // keep character
        }
    }
}
