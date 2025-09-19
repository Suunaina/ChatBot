package com.chatbot.chatbot_web;

import java.util.Scanner;

public class ChatBotApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ChatBot bot = new ChatBot("faqs.txt"); // since faqs.txt is in chatbot-web folder
        System.out.println("🤖 ChatBot ready! Type 'bye' to exit.");

        while (true) {
            System.out.print("You: ");
            String userInput = sc.nextLine();

            if (userInput.equalsIgnoreCase("bye")) {
                System.out.println("Bot: " + bot.getResponse(userInput));
                break;
            }

            String response = bot.getResponse(userInput);
            System.out.println("Bot: " + response);
        }

        sc.close();
        System.out.println("Chat ended. See you soon! 👋");
    }
}
