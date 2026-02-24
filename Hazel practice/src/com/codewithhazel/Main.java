package com.codewithhazel;

import java.awt.*;
import java.util.Arrays;
import java.util.Date;

//public class Main {
   // public static void main(String[] args) {
    //    byte age = 30;
     //   Date now = new Date();
      //  System.out.println(now);
   // }
//}
//public class Main {
    //public static void main(String[] args){
        //Point point1 = new Point(1,1);
        //Point point2 = point1;
        //point1.x = 2;
        //System.out.println(point2);
    //}
//}

//public class Main {
    //public static void main(String[] args){
        //String message = "Hello World" + "!!";
        //System.out.println(message.replace("!","*" ));
        //System.out.println(message);
   // }
//}

//public class Main{
    //public static void main (String[] args) {
        // c:\Windows\...
        //String message = "c\\Windos\\...";
        //System.out.println(message);

   // }
//}

//public class Main{
    //public static void main(String[] args){
        //int[] numbers = {2,3,5,1,4};
        //Arrays.sort(numbers);

        //System.out.println(Arrays.toString(numbers));
    //}
//}

public class Main{
    public static void main(String[] args){
        int[][] numbers = {{1, 2, 3}, {4, 5, 6}};
        numbers[0][0] = 1;
        System.out.println(Arrays.deepToString(numbers));
    }
}