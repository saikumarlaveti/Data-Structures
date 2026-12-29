package DSA_360.Day_01_RoadMap.ScannerMethods;

import java.util.Arrays;
import java.util.Scanner;

public class Scanner_01 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Length of the Array : ");
        int length = sc.nextInt();
        int[] arr = new int[length];
        for(int i = 0;i<length;i++){
            arr[i] = sc.nextInt();
        }
        System.out.println("Entered Array is : " + Arrays.toString(arr));

        String name = sc.next();
        System.out.println(name);
        String name1 = sc.nextLine();
        System.out.println(name1);
    }
}


/*
Common Scanner methods
Method	                                    Purpose
nextInt()	                                    Reads an integer
nextLong()	                                Reads a long
nextDouble()	                            Reads a decimal
next()	                                        Reads one word
nextLine()	                                Reads an entire line
nextBoolean()	                        Reads a boolean
 */
