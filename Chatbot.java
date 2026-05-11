import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class Chatbot {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Welcome to the K's Restaurant!");
        System.out.println("You can ask me about the menu, cost, contact details or reservations!");

        while (true) {
            System.out.print("\nYou: ");
            String userInput = scanner.nextLine().toLowerCase();

            if (userInput.contains("menu"))
            {
                System.out.println("Chatbot: Our menu includes pasta, pizza, salads, and desserts.");
            } else if (userInput.contains("cost") || userInput.contains("price") || userInput.contains("how much")) {
                System.out.println("Chatbot: The average cost per person is around $20.");
            } else if (userInput.contains("contact") || userInput.contains("phone")) {
                System.out.println("Chatbot: You can contact us at +91-1234567890");
            } else if (userInput.contains("reservation") || userInput.contains("book")) {
                System.out.println("Chatbot: To make a reservation, please call us at +91-1234567890 or visit our website at https://k-rest.io");
            } else if (userInput.contains("hours")) {
                System.out.println("Chatbot: We are open from 11 AM to 10 PM, Monday to Sunday.");
            } else if (userInput.contains("date") || userInput.contains("time")) {
                LocalDateTime now = LocalDateTime.now();
                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
                System.out.println("Chatbot: Today's date and time is " + now.format(formatter) + ".");
            } else if (userInput.contains("how are you") || userInput.contains("how's it going") || userInput.contains("sup")) {
                System.out.println("Chatbot: I'm just a bot, but I'm here to help you! How can I assist you today?");
            } else if (userInput.contains("meow")) {
                System.out.println("Meow meow meow!");
            } else if (userInput.contains("exit") || userInput.contains("quit")) {
                System.out.println("Chatbot: Thank you for chatting with us! Have a great day!");
                break;
            } else {
                System.out.println("Chatbot: I'm sorry, I didn't understand that. Can you ask something else?");
            }
        }
        scanner.close();
    }
}