/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Viva2;

/**
 *
 * @author ethan
 */
import java.util.Scanner;
public class Q2 {
    
    public static String compress(String message){
        String compressed = "";
        int i = 0;

        while (i < message.length()) {
            char current = message.charAt(i);
            int count = 1;

            while (i + count < message.length() && message.charAt(i + count) == current) {
                count++;
            }

        compressed += "" + current + count;
        i += count;
        }

            return compressed;
        }
    
    public static boolean isValidMessage(String message){
        if (message == null) {
            return false;
        }
        if (message.length() < 1 || message.length() > 99) {
            return false;
        }

        int i = 0;
        while (i < message.length()) {
            char letter = message.charAt(i);
            if (letter < 'A' || letter > 'Z') {
                return false;
            }
            i++;
        }
        return true;
    }
    public static boolean isValidEncoded(String encoded) {
        if (encoded.length() < 1 || encoded.length() > 100) {
            return false;
        }

        int i = 0;
        while (i < encoded.length()) {
            char letter = encoded.charAt(i);
            if (letter < 'A' || letter > 'Z') {
                return false;
            }
            i++;

            if (i >= encoded.length()) {
                return false;
            }
            char firstDigit = encoded.charAt(i);
            if (firstDigit < '1' || firstDigit > '9') {
                return false;
            }
            i++;

            if (i < encoded.length()) {
                char nextChar = encoded.charAt(i);
                if (nextChar >= '0' && nextChar <= '9') {
                    i++;
                }
            }
        }

        return true;
    }
    
    public static String decompress(String encoded){
        String decompressed = "";
    int i = 0;

    while (i < encoded.length()) {
        char letter = encoded.charAt(i);
        i++;

        int count = encoded.charAt(i) - '0';
        i++;

        if (i < encoded.length()) {
            char nextChar = encoded.charAt(i);
            if (nextChar >= '0' && nextChar <= '9') {
                count = count * 10 + (nextChar - '0');
                i++;
            }
        }

        for (int c = 0; c < count; c++) {
            decompressed += letter;
        }
    }

    return decompressed;
    }
    
    public static void main(String[] args) {
        int choice;
        String message,encoded;
        Scanner in = new Scanner(System.in);
        do{
            System.out.println("1:Compress");
            System.out.println("2:Decompress");
            System.out.println("0:Exit");
            System.out.print("Enter Choice: ");
            choice = in.nextInt();
            in.nextLine();
            if (choice == 1){
                System.out.print("Enter message: ");
                message = in.nextLine();
                if(isValidMessage(message)){
                System.out.println("Compressed message: " + compress(message));
                }
                else {
                    System.out.println("Invalid message.");
                }
            }
            if (choice == 2){
                System.out.print("Enter encoded message: ");
                encoded = in.nextLine();
                if (isValidEncoded(encoded)){
                    System.out.println("decompressed message: " + decompress(encoded));
                }
                else{
                    System.out.println("Invalid encoded message.");
                }
            }
            System.out.println("");
        }
        while(choice != 0);
        System.out.print("Program ended.");
    }
}
