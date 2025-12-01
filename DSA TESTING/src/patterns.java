import java.util.Scanner;

public class patterns {
    public static  void  main(String[] args) {
           patterns1(4,1);
    }

  static  void patterns1(int r , int c ) {
        if(r == 0){
            return;
        }
        if(r > c){

            patterns1(r, c+1);
            System.out.print("*");
        }else {

            patterns1(r-1, 0);
            System.out.println("");
        }
  }


    static  void patterns2(int r , int c ) {
        if(r == 0){
            return;
        }
        if(c < r){
            System.out.print("*");
            patterns2(r, c+1);
        }else {
            System.out.println("");
            patterns2(r-1, 0);
        }
    }

}
