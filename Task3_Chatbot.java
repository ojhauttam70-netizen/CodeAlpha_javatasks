import java.util.Scanner;

public class Task3_Chatbot {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("🤖 Chatbot: Hello! Type 'bye' to exit.");

        while (true) {
            System.out.print("You: ");
            String input = sc.nextLine().toLowerCase();

            if (input.contains("hi") || input.contains("hello")) {
                System.out.println("Chatbot: Hi there! How can I help?");
            } else if (input.contains("how are you")) {
                System.out.println("Chatbot: I'm doing great, thanks for asking!");
            } else if (input.contains("bye")) {
                System.out.println("Chatbot: Goodbye! Have a nice day!");
                break;
            } else {
                System.out.println("Chatbot: Sorry, I don’t understand that.");
            }
        }

        sc.close();
    }
}