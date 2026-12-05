/*
Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
*/
package Viva2;
/**
*
@author wenguan
*/
import java.util.Scanner;
public class Q1 {

    static int[][] lockers = {{10, 20, 30}, {20, 30, 40}, {30, 40, 50}};

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Constraint 1
        int[] available;
        while (true) {
            System.out.print("Enter available lockers (Small Medium Large): ");
            String num = input.nextLine().trim();
            available = changeForm(num);
            if (available.length == 3 && available[0] >= 0 && available[0] <= 20 && available[1] >= 0 && available[1] <= 20 && available[2] >= 0 && available[2] <= 20) {
                break;
            }
            System.out.println("Invalid input. Each locker quantity must be between 0 and 20.");
        }

        // Constraint 2
        int numParcel;
        while (true) {
            System.out.print("Enter numbers of parcels: ");
            numParcel = input.nextInt();
            input.nextLine();
            if (numParcel >= 1 && numParcel <= 20) {
                break;
            }
            System.out.println("Invalid input. Number of parcels must be between 1 and 20.");
        }

        // Constraint 3
        int[][] parcelInformation = new int[numParcel][3];
        for (int i = 0; i < numParcel; i++) {
            while (true) {
                System.out.print("Parcel " + (i + 1) + " dimensions: ");
                String parcel = input.nextLine();
                int[] dims = changeForm(parcel);
                if (dims.length == 3 && dims[0] >= 1 && dims[0] <= 100 && dims[1] >= 1 && dims[1] <= 100 && dims[2] >= 1 && dims[2] <= 100) {
                    parcelInformation[i] = dims;
                    sortDimensions(parcelInformation[i]);
                    break;
                }
                System.out.println("Invalid input. Each parcel dimension must be between 1 and 100.");
            }
        }

        for (int i = 0; i < parcelInformation.length; i++) {
            int locker = assignLocker(parcelInformation[i], available);
            if (locker == -1 && canFit(parcelInformation[i], lockers[2])) {
                locker = -2;
            }
            System.out.print("Parcel " + (i + 1) + ": ");
            switch (locker) {
                case 0 ->
                    System.out.println("Small locker assigned.");
                case 1 ->
                    System.out.println("Medium locker assigned.");
                case 2 ->
                    System.out.println("Large locker assigned.");
                case -1 ->
                    System.out.println("Parcel exceeds all locker sizes.");
                default ->
                    System.out.println("No suitable locker available.");
            }
        }
        System.out.println("Remaining lockers :");
        System.out.println("Small: " + available[0]);
        System.out.println("Medium: " + available[1]);
        System.out.println("Large: " + available[2]);
    }

    //bubble sort
    public static void sortDimensions(int[] dimensions) {
        for (int i = 1; i < dimensions.length; i++) {
            for (int j = 0; j < dimensions.length - 1; j++) {
                if (dimensions[j] > dimensions[j + 1]) {
                    int temp = dimensions[j];
                    dimensions[j] = dimensions[j + 1];
                    dimensions[j + 1] = temp;
                }
            }
        }
    }

    public static boolean canFit(int[] parcel, int[] locker) {
        if ((parcel[0] <= locker[0]) && (parcel[1] <= locker[1]) && (parcel[2] <= locker[2])) {
            return true;
        } else {
            return false;
        }
    }

    public static int assignLocker(int[] parcel, int[] available) {
        for (int i = 0; i < 3; i++) {
            if (canFit(parcel, lockers[i]) == true) {
                int j = i;
                while (j < 3) {
                    if (available[j] > 0) {
                        available[j]--;
                        return j;
                    } else {
                        j++;
                    }
                }
                return -1; //no suitable locker
            }
        }
        return -1; //parcel too big
    }

    public static int[] changeForm(String dimension) {
        String[] strDimension = dimension.split(" ");
        int[] intDimension = new int[strDimension.length];
        for (int i = 0; i < intDimension.length; i++) {
            intDimension[i] = Integer.parseInt(strDimension[i]);
        }
        return intDimension;
    }
}
