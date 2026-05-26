/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.quick_chat;

/**
 *
 * @author Student
 */
import java.util.Scanner;
import java.util.Random;
import java.io.FileWriter;
import java.io.IOException;
import java.io.File;

public class Quick_chat {

    static Scanner scanner = new Scanner(System.in);
    static int messageCount = 0;

    public static void startChat() {

        int choice;

        do {

            System.out.println("\n===== QUICKCHAT MENU =====");
            System.out.println("1. Selection Quick Chat");
            System.out.println("2. Send Quickchat");
            System.out.println("3. Quit");

            System.out.print("Enter choice: ");

            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {

                case 1:

                    System.out.println("Select Quick Chat selected.");
                    System.out.println("Feature coming soon.");

                    break;

                case 2:

                    System.out.println("\n=== SEND QUICKCHAT ===");

                    String recipient;

                    do {

                        System.out.print(
                                "Enter recipient (must start with +27 format): "
                        );

                        recipient = scanner.nextLine();

                        if (recipient.matches("^\\+27\\d{9}$")) {

                            break;

                        } else if (recipient.startsWith("+27")) {

                            System.out.println("Incomplete numbers: Please enter 9 digits.");

                        } else {

                            System.out.println("Invalid format: Must start with +27.");
                        }

                    } while (true);

                    System.out.print(
                            "Enter message (max 250 characters): "
                    );

                    String message = scanner.nextLine();
                    
                    if (message.trim().isEmpty()) {

                        System.out.println("Message cannot be empty.");
                        break;
                    }

                    if (message.length() > 250) {

                        System.out.println("Message too long.");
                        break;
                        
                    }

                    String messageId = generateMessageId();

                    messageCount++;

                    String messageHash = generateMessageHash(
                            messageId,
                            messageCount,
                            message
                    );

                    System.out.println("\n===== MESSAGE DETAILS =====");
                    System.out.println("Recipient   : " + recipient);
                    System.out.println("Message     : " + message);
                    System.out.println("Message ID  : " + messageId);
                    System.out.println("Message Hash: " + messageHash);

                    System.out.println("\nChoose option:");
                    System.out.println("1 - Send Message");
                    System.out.println("0 - Discard Message");
                    System.out.println("2 - Store Message");

                    int subChoice = scanner.nextInt();
                    scanner.nextLine();

                    switch (subChoice) {

                        case 1:

                            System.out.println("Message sent successfully.");
                            break;

                        case 0:

                            System.out.println("Message discarded.");
                            break;

                        case 2:

                            saveMessageToJson(
                                    recipient,
                                    message,
                                    messageId,
                                    messageHash
                            );

                            System.out.println("Message saved Successfully!");
                            break;

                        default:

                            System.out.println("Invalid option.");
                    }

                    break;

                case 3:

                    System.out.println("Exiting...");
                    break;

                default:

                    System.out.println("Invalid choice.");
            }

        } while (choice != 3);
    }

    private static String generateMessageId() {

        Random random = new Random();

        StringBuilder id = new StringBuilder();

        for (int i = 0; i < 10; i++) {

            id.append(random.nextInt(10));
        }

        return id.toString();
    }

    private static String generateMessageHash(
            String messageId,
            int count,
            String message
    ) {

        String[] words = message.trim().split("\\s+");

        String first = words.length > 0 ? words[0] : "";

        String last = words.length > 1
                ? words[words.length - 1]
                : first;

        return messageId.substring(0, 2)
                + ":"
                + count
                + ":"
                + first.toUpperCase()
                + last.toUpperCase();
    }

    private static void saveMessageToJson (
            String recipient,
            String message,
            String messageId,
            String messageHash
    ) 
    {

        try {

            File file = new File("messages.json");

            FileWriter writer = new FileWriter(file, true);

            writer.write("{\n");
            writer.write("  \"recipient\": \"" + recipient + "\",\n");
            writer.write("  \"message\": \"" + message + "\",\n");
            writer.write("  \"messageId\": \"" + messageId + "\",\n");
            writer.write("  \"messageHash\": \"" + messageHash + "\"\n");
            writer.write("}\n\n");

            writer.close();

        } catch (IOException e) {

            System.out.println("Error saving message.");
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {

        startChat();
    }
}
