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
public class Q3 {

    public static int[] calculateScores(int[] brightness) {
        int n = brightness.length;
        int[] scores = new int[n];
        for (int i=0; i<n; i++) {
            int prev = brightness[(i-1+n)%n];
            int next = brightness[(i+1)%n];
            scores[i] = prev + brightness[i] + next;
        }
        return scores;
    }

    public static int findDarkestLight(int[] scores) {
        int index = 0;
        for (int i=1; i<scores.length; i++) {
            if (scores[i] < scores[index]) {
                index = i;
            }
        }
        return index;
    }

    public static int longestFaultyRun(int[] brightness) {
        int n = brightness.length;
        int longest = 0;
        int current = 0;
        for (int i = 0; i < 2*n; i++) {
            if (brightness[i%n] == 0) {
                current++;
                if (current > longest) {
                    longest = current;
                }
            } else {
                current = 0;
            }
        }
        if (longest > n) {
            longest = n;
        }
        return longest;
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Enter number of lights: ");
        int n = in.nextInt();
        while (n<3 || n>20) {
            System.out.print("Please enter a value from 3 to 20: ");
            n = in.nextInt();
        }

        int[] brightness = new int[n];
        System.out.print("Enter brightness readings: ");
        for (int i=0; i<n; i++) {
            brightness[i] = in.nextInt();
            while (brightness[i]<0 || brightness[i]>100) {
                System.out.print("Please enter a value from 0 to 100: ");
                brightness[i] = in.nextInt();
            }
        }

        int[] scores = calculateScores(brightness);
        int darkest = findDarkestLight(scores);
        int faulty = longestFaultyRun(brightness);

        System.out.print("Neighbourhood scores:");
        for (int i=0; i<scores.length; i++) {
            System.out.print(" " + scores[i]);
        }
        System.out.println();
        System.out.println("Darkest neighbourhood: Light " + (darkest + 1));
        System.out.println("Lowest score: " + scores[darkest]);
        System.out.println("Longest faulty sequence: " + faulty);
    }
}

