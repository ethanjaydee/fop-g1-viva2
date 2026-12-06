/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Viva_2;
import java.util.Scanner;
/**
 *
 * @author lauhiapzhi
 */
public class Q4 {

    public static double[] calculateWorkshopAverages(int[][] ratings){
        int participants=ratings.length;
        int workshops=ratings[0].length;
        double[] averages = new double[workshops];
        for(int j=0; j<workshops; j++){
            int sum=0;
            for(int i=0; i<participants; i++){
                sum += ratings[i][j];
            }
            averages[j] = (double)sum/participants;
        }
        return averages;
    }

    public static double calculatePositivePercentage(int[][] ratings, int workshopIndex){
        int count=0;
        for(int i=0; i<ratings.length; i++){
            if(ratings[i][workshopIndex]>=4){
                count++;
            }
        }
        return count*100.0/ratings.length;
    }

    public static int findBestWorkshop(double[] averages) {
        int best=0;
        for (int j=1; j<averages.length; j++) {
            if (averages[j]>averages[best]) {
                best = j;
            }
        }
        return best;
    }

    public static int findMostSatisfiedParticipant(int[][] ratings) {
        int best=0;
        int bestSum=0;
        for (int i=0; i<ratings.length; i++) {
            int sum = 0;
            for (int j=0; j<ratings[i].length; j++) {
                sum += ratings[i][j];
            }
            if (i==0||sum>bestSum) {
                bestSum=sum;
                best=i;
            }
        }
        return best;
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Enter number of participants: ");
        int participants = in.nextInt();
        while (participants<2 || participants>10) {
            System.out.print("Invalid. Enter a value from 2 to 10: ");
            participants = in.nextInt();
        }
        System.out.print("Enter number of workshops: ");
        int workshops = in.nextInt();
        while (workshops<2 || workshops>5) {
            System.out.print("Invalid. Enter a value from 2 to 5: ");
            workshops = in.nextInt();
        }

        int[][] ratings = new int[participants][workshops];
        for (int i=0; i<participants; i++) {
            System.out.print("Participant " + (i + 1) + " ratings: ");
            for (int j=0; j<workshops; j++) {
                ratings[i][j] = in.nextInt();
                while (ratings[i][j]<1 || ratings[i][j]>5) {
                    System.out.print("Invalid. Enter a value from 1 to 5: ");
                    ratings[i][j] = in.nextInt();
                }
            }
        }

        double[] averages = calculateWorkshopAverages(ratings);

        System.out.println();
        System.out.println("Workshop Average Positive (%) Target");
        for (int j=0; j<workshops; j++) {
            double positive = calculatePositivePercentage(ratings, j);
            String target;
            if (positive >= 75) {
                target = "Achieved";
            } else {
                target = "Not Achieved";
            }
            System.out.printf("%-8d %-7.2f %-12.2f %s%n", j + 1, averages[j], positive, target);
        }

        System.out.println("Best workshop: Workshop " + (findBestWorkshop(averages) + 1));
        System.out.println("Most satisfied participant: Participant "
                + (findMostSatisfiedParticipant(ratings) + 1));
    }
}
