import java.util.Scanner;
import java.io.FileWriter;

public class QuickChat {

    static Scanner input = new Scanner(System.in);

    // Arrays
    static String[] sentMessages = new String[100];
    static String[] storedMessages = new String[100];
    static String[] messageHashes = new String[100];

    static int sentCount = 0;
    static int storedCount = 0;

    public static void main(String[] args) {

        // ================= LOGIN =================

        System.out.println("===================================");
        System.out.println("         QUICKCHAT LOGIN");
        System.out.println("===================================");

        System.out.print("Enter Username: ");
        String username = input.nextLine();

        System.out.print("Enter Password: ");
        String password = input.nextLine();

        // Login Validation
        if (username.equals("admin") && password.equals("12345")) {

            System.out.println("\nWelcome to QuickChat.");

            int option;

            do {

                // ================= MENU =================

                System.out.println("\n==============================");
                System.out.println("            MENU");
                System.out.println("==============================");
                System.out.println("1. Send Messages");
                System.out.println("2. Show recently sent messages");
                System.out.println("3. Quit");
                System.out.print("Choose an option: ");

                option = input.nextInt();
                input.nextLine();

                switch (option) {

                    case 1 -> {

                        System.out.print("\nHow many messages would you like to send? ");
                        int numMessages = input.nextInt();
                        input.nextLine();

                        for (int i = 1; i <= numMessages; i++) {

                            System.out.println("\n==============================");
                            System.out.println("         MESSAGE " + i);
                            System.out.println("==============================");

                            // ================= MESSAGE ID =================

                            System.out.print("Enter Message ID: ");
                            String messageID = input.nextLine();

                            if (checkMessageID(messageID)) {

                                System.out.println("Message ID captured successfully.");

                            } else {

                                System.out.println("Message ID incorrectly formatted.");
                            }

                            // ================= RECIPIENT NUMBER =================

                            System.out.print("Enter Recipient Number: ");
                            String recipient = input.nextLine();

                            if (checkRecipientCell(recipient)) {

                                System.out.println("Cell phone number successfully captured.");

                            } else {

                                System.out.println("Cell phone number incorrectly formatted.");
                            }

                            // ================= MESSAGE =================

                            System.out.print("Enter your message: ");
                            String message = input.nextLine();

                            if (message.length() > 250) {

                                int extra = message.length() - 250;

                                System.out.println("Message exceeds 250 characters by "
                                        + extra + " characters.");

                            } else {

                                System.out.println("Message ready to send.");

                                // ================= HASH =================

                                String hash = createMessageHash(messageID, i, message);

                                System.out.println("Message Hash: " + hash);

                                // Store Hash
                                messageHashes[sentCount] = hash;

                                // ================= SEND MESSAGE =================

                                SentMessage(message);
                            }
                        }
                    }

                    case 2 -> {

                        System.out.println("\n===== RECENTLY SENT MESSAGES =====");

                        if (sentCount == 0) {

                            System.out.println("No messages have been sent.");

                        } else {

                            for (int i = 0; i < sentCount; i++) {

                                System.out.println("\nMessage " + (i + 1));
                                System.out.println("Hash: " + messageHashes[i]);
                                System.out.println("Message: " + sentMessages[i]);
                            }
                        }
                    }

                    case 3 -> {

                        System.out.println("\nThank you for using QuickChat.");
                        System.out.println("Program Closed.");
                    }

                    default -> System.out.println("Invalid option.");
                }

            } while (option != 3);

        } else {

            System.out.println("\nLogin failed.");
        }
    }

    // =================================================
    // CHECK MESSAGE ID
    // =================================================

    public static boolean checkMessageID(String messageID) {

        return messageID.length() <= 10;
    }

    // =================================================
    // CHECK RECIPIENT CELL NUMBER
    // =================================================

    public static boolean checkRecipientCell(String recipient) {

        return recipient.startsWith("+27") && recipient.length() <= 12;
    }

    // =================================================
    // CREATE MESSAGE HASH
    // =================================================

    public static String createMessageHash(String messageID,
                                           int messageNumber,
                                           String message) {

        String[] words = message.split(" ");

        String firstWord = words[0].toUpperCase();

        String lastWord = words[words.length - 1].toUpperCase();

        String hash = messageID.substring(0, 2)
                + ":" + messageNumber
                + ":" + firstWord + lastWord;

        return hash;
    }

    // =================================================
    // SEND / STORE / DISREGARD MESSAGE
    // =================================================

    public static void SentMessage(String message) {

        System.out.println("\nChoose an option:");
        System.out.println("1. Send Message");
        System.out.println("2. Disregard Message");
        System.out.println("3. Store Message");
        System.out.print("Select option: ");

        int choice = input.nextInt();
        input.nextLine();

        switch (choice) {

            case 1 -> {

                sentMessages[sentCount] = message;
                sentCount++;

                System.out.println("Message successfully sent.");
            }

            case 2 -> System.out.println("Message disregarded.");

            case 3 -> storeMessage(message);

            default -> System.out.println("Invalid option selected.");
        }
    }

    // =================================================
    // STORE MESSAGE IN JSON FORMAT
    // =================================================

    public static void storeMessage(String message) {

        try {

            String jsonMessage =
                    "{ \"Message\" : \"" + message + "\" }";

            // Store in array
            storedMessages[storedCount] = jsonMessage;

            storedCount++;

            // Save to JSON file
            FileWriter file =
                    new FileWriter("storedMessages.json", true);

            file.write(jsonMessage);

            file.write(System.lineSeparator());

            file.close();

            System.out.println("Message successfully stored in JSON format.");

            System.out.println(jsonMessage);

        } catch (Exception e) {

            System.out.println("Error storing message.");
        }
    }
}