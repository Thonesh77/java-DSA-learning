public class subset {
    public static void main(String[] args) {
        set1("" , "abc");
    }

    static void set1(String p , String up){
        if (up.isEmpty()) {
            System.out.println(p); // if the un process argument hit empty retunr the process
            return;
        }

        char ch = up.charAt(0); // to get the first index of the in un process

        // include the character
        set1(p + ch, up.substring(1)); // p have the the value and + ch contains the char at the time  , up.substrig id use to remove that

        // exclude the character
        set1(p, up.substring(1)); //here removing the char
        set1(p + (ch + 0), up.substring(1));
    }
}
