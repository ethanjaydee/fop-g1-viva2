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

    public static int findClosingBracket(String encoded, int openIndex) {
        int depth = 0;
        for (int i = openIndex; i < encoded.length(); i++) {
            char ch = encoded.charAt(i);
            if (ch == '[') {
                depth++;
            } else if (ch == ']') {
                depth--;
                if (depth == 0) {
                    return i;
                }
            }
        }
        return -1;
    }

    public static String expandRoute(String encoded) {
        String result = "";
        int i = 0;

        while (i < encoded.length()) {
            char ch = encoded.charAt(i);

            if (ch >= '2' && ch <= '9') {
                int repeatCount = ch - '0';
                int openIndex = i + 1; 
                int closeIndex = findClosingBracket(encoded, openIndex);

                String inner = encoded.substring(openIndex + 1, closeIndex);
                String expandedInner = expandRoute(inner);

                for (int r = 0; r < repeatCount; r++) {
                    result = result + expandedInner;
                }
                i = closeIndex + 1;
            } else {
                result = result + ch;
                i++;
            }
        }

        return result;
    }

    public static int[] simulateRoute(String route) {
        int x = 0;
        int y = 0;
        int returnCount = 0;

        for (int i = 0; i < route.length(); i++) {
            char cmd = route.charAt(i);
            switch (cmd) {
                case 'U':
                    y++;
                    break;
                case 'D':
                    y--;
                    break;
                case 'L':
                    x--;
                    break;
                case 'R':
                    x++;
                    break;
                default:
                    break;
            }
            if (x == 0 && y == 0) {
                returnCount++;
            }
        }

        return new int[] {x, y, returnCount};
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Enter encoded route: ");
        String encoded = in.next();

        String expanded = expandRoute(encoded);
        int[] stats = simulateRoute(expanded);

        System.out.println();
        System.out.println("Expanded route: " + expanded);
        System.out.println("Total movements: " + expanded.length());
        System.out.println("Final position: (" + stats[0] + ", " + stats[1] + ")");
        System.out.println("Returns to origin: " + stats[2]);

        in.close();
    }

    
}
