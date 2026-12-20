package com.jdc.basic;

import java.util.Scanner;
import java.util.concurrent.ThreadLocalRandom;

public class Application {

    private static Scanner scanner = new Scanner(System.in);

    static void main() {
        // Show Welcome Message
        showTitle("Welcome to BKT Game");

        do {
            GameItem.showGameItems();

            var userItem = getUserSelectedItem();
            var userSelectedItem = GameItem.getItem(userItem);
            System.out.println("You choose %s.".formatted(userSelectedItem));

            // get system selected item
            var systemItem = ThreadLocalRandom.current().nextInt(1, 4);
            var systemSelectedItem = GameItem.getItem(systemItem);
            System.out.println("System choose %s.".formatted(systemSelectedItem));

            // show result
            var result = userSelectedItem.fight(systemSelectedItem);
            System.out.println(result);

            System.out.println();

        } while (askUserToPlayAgain());

        // Show Final Message
        showTitle("Thank you!");
    }

    private static int getUserSelectedItem() {
        var userItemInput = getUserInput("Select Item No. : ");
        System.out.println();
        return Integer.parseInt(userItemInput);
    }

    private static boolean askUserToPlayAgain() {
        var userDecision = getUserInput("""
                    Do you want to play again? (Y/Other)
                    You choose : """);
        return "Y".equalsIgnoreCase(userDecision);
    }

    private static String getUserInput(String message) {
        System.out.print(message);
        return scanner.nextLine();
    }

    private static void showTitle(String message) {
        System.out.println("""
                ==================================
                %s
                ==================================""".formatted(message));
    }
}
