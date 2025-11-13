package metarraymenu;

import java.util.Scanner;

public class Ej1 {
    public static Scanner scanner = new Scanner(System.in);
    public static void main(String[] args) {

    }
    public static int cant() {
        System.out.println("Introduce un número");
        int num = scanner.nextInt();
        scanner.nextLine();
        if (num <= 0) {
            System.out.println(num + " es menor, introduce otro");
            num = scanner.nextInt();
            scanner.nextLine();
        }
        return num;
    }
    public static int[] array(){
        int num = cant();
        int[] nums = new int[num];
        for(int i = 0; i < nums.length; i++){
            System.out.println("Introduce el número " + i);
            nums[i] = scanner.nextInt();
            scanner.nextLine();
        }
        return nums;
    }
    //public static int numMax(int[] nums){
      //  int max = 0;
      //  for(int i = 0; i < nums.length; i++){
       //     while(max < nums[i]){
       //         max = nums[i];
       //     }
      //  }
    //}
}
