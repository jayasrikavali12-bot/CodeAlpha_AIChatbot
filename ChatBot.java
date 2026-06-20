import java.util.Scanner;

public class ChatBot {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("=== AI ChatBot ===");
        System.out.println("Type 'bye' to exit.");

        while (true) {

            System.out.print("\nYou: ");
            String msg = sc.nextLine().toLowerCase();

            if (msg.equals("hello") || msg.equals("hi")) {
                System.out.println("Bot: Hello! How can I help you?");
            }

            else if (msg.equals("how are you")) {
                System.out.println("Bot: I am fine. Thank you!");
            }

            else if (msg.equals("what is your name")) {
                System.out.println("Bot: My name is Java AI ChatBot.");
            }

            else if (msg.equals("who created you")) {
                System.out.println("Bot: I was created using Java.");
            }

            else if (msg.equals("bye")) {
                System.out.println("Bot: Goodbye!");
                break;
            }

            else {
                System.out.println("Bot: Sorry, I don't understand.");
            }
        }

        sc.close();
    }
}
