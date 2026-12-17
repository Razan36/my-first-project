
package javaapplication11;

import java.util.Scanner;


public class JavaApplication11 {

    
    public static void main(String[] args) {
      Scanner s=new Scanner(System.in);
        System.out.print("Enter max number: ");
        int n=s.nextInt();
        for (int i = 0; i < n; i++) {
            System.out.print("*");
        }
        System.out.println("");
    }
}   

