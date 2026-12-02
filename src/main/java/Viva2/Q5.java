/*
- Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
- Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Viva2;

/**
 *
 * - @author wenguan
 */
import java.util.Scanner;

public class Q5 {

    public static void main(String[] args) {
        //dimension
        int[] dimension = new int[2];
        Scanner input = new Scanner(System.in);
        while (true) {
            System.out.print("Enter rows and seats per row: ");
            for (int i = 0; i < dimension.length; i++) {
                dimension[i] = input.nextInt();
            }
            //Constraints 1 & 2
            if (dimension[0] >= 1 && dimension[0] <= 5 && dimension[1] >= 3 && dimension[1] <= 10) {
                break;
            }
            System.out.println("Invalid input. Rows must be 1-5 and seats per row must be 3-10.");
        }

        //initial arrangement
        int[][] theatre = new int[dimension[0]][dimension[1]];
        
        while(true){
            boolean is01=true;
            for (int row = 0; row < theatre.length; row++) {
            System.out.print("Enter row " + (row + 1) + ": ");
            for (int col = 0; col < theatre[row].length; col++) {
                theatre[row][col] = input.nextInt();
                 //Constraints 4
                if(theatre[row][col]!=0 && theatre[row][col]!=1)
                    is01=false;
            }
            }
            if(is01)
                break;
        }
        

        //request
        int request;
        while (true) {
            System.out.print("Enter number of booking requests: ");
            request = input.nextInt();
            //Constraints 3
            if (request >= 1 && request <= 10) {
                break;
            }
            System.out.println("Invalid input. Booking requests must be 1-10.");
        }

        int[] groupSizes = new int[request];
        for (int i = 0; i < request; i++) {
            //Constraints 4
            do{
                System.out.print("Enter group size for request " + (i + 1) + ": ");
                groupSizes[i] = input.nextInt();
            }while(groupSizes[i]<1 || groupSizes[i]>dimension[1]);
        }
        System.out.println();
        //show assign row
        for (int i = 0; i < request; i++) {
            System.out.println("Request " + (i + 1) + ":");
            boolean success = bookGroup(theatre, groupSizes[i]);
            if (success == false) {
                System.out.println("Booking unsuccessful.");
            }
            displaySeats(theatre);
        }
    }

    public static int findConsecutiveSeats(int[] row, int groupSize) {
        int count = 0;
        for (int i = 0; i < row.length; i++) {
            switch (row[i]) {
                case 0 ->
                    count++;
                default -> {
                    if (count >= groupSize) {
                        return (i - count);
                    } else {
                        count = 0;
                    }
                }
            }
        }
        if (count >= groupSize) {
            return (row.length - count);
        }
        return -1;
    }

    public static boolean bookGroup(int[][] seats, int groupSize) {
        for (int i = 0; i < seats.length; i++) {
            int index = findConsecutiveSeats(seats[i], groupSize);
            if (index != -1) {
                System.out.printf("Booked Row %d, Seats %d-%d.\n", i + 1, index + 1, index + groupSize);
                for (int j = 0; j < groupSize; j++) {
                    seats[i][index + j] = 1;
                }
                return true;
            }
        }
        return false;
    }

    public static void displaySeats(int[][] seats) {
        for (int row = 0; row < seats.length; row++) {
            for (int col = 0; col < seats[row].length; col++) {
                System.out.print(seats[row][col]);
            }
            System.out.println();
        }
    }
}
