package ArrayPractice;

import java.util.Scanner;

public class RotateLeft {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of array:");
        int n = sc.nextInt();
        int arr[] = new int[5];
        for(int i=0; i<n; i++) {
            System.out.println("Enter the element:" + (i+1));
            arr[i] = sc.nextInt();
        }
        System.out.println("Enter the no rotations: ");
        int rotate = sc.nextInt();
        while(rotate > 0) {
            int temp = arr[0];
            for(int i=1; i<n; i++) {
                arr[i-1] = arr[i];
            }
            arr[n-1] = temp;
            rotate--;
        }
        for(int i : arr) {
            System.out.println(i + "");
        }
    }
}

