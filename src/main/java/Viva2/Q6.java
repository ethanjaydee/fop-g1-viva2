/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Viva2;

/**
 *
 * @author Yue Herng
 */

import java.util.Scanner;


public class Q6 {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Enter encoded route: ");
        String encoded = in.next();

        String expanded = expandRoute(encoded);
        int[] res = simulateRoute(expanded);

        System.out.println("Expanded route: " + expanded);
        System.out.println("Total movements: " + expanded.length());
        System.out.println("Final position: (" + res[0] + ", " + res[1] + ")");
        System.out.println("Returns to origin: " + res[2]);

        in.close();
    }

    public static int findClosingBracket(String encoded, int openIndex) {
        int count = 0;

        for (int i = openIndex; i < encoded.length(); i++) {
            char c = encoded.charAt(i);
            if (c == '[') {
                count++;
            } else if (c == ']') {
                count--;
                if (count == 0) {
                    return i;
                }
            }
        }
        return -1;
    }

    public static String expandRoute(String encoded) {
        String output = "";
        int i = 0;

        while (i < encoded.length()) {
            char c = encoded.charAt(i);

            if (c >= '2' && c <= '9') {
                int repeat = c - '0';
                int open = i + 1;
                int close = findClosingBracket(encoded, open);

                String inside = encoded.substring(open + 1, close);
                String expandedInside = expandRoute(inside);

                for (int j = 0; j < repeat; j++) {
                    output += expandedInside;
                }

                i = close + 1;
            } else {
                output += c;
                i++;
            }
        }

        return output;
    }

    public static int[] simulateRoute(String route) {
        int x = 0;
        int y = 0;
        int returns = 0;

        for (int i = 0; i < route.length(); i++) {
            char move = route.charAt(i);

            if (move == 'U') {
                y++;
            } else if (move == 'D') {
                y--;
            } else if (move == 'L') {
                x--;
            } else if (move == 'R') {
                x++;
            }

            if (x == 0 && y == 0) {
                returns++;
            }
        }

        int[] result = {x, y, returns};
        return result;
    }
}