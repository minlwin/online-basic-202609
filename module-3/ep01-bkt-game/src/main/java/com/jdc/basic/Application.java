package com.jdc.basic;

import java.util.Scanner;
import java.util.concurrent.ThreadLocalRandom;

public class Application {

    private static Scanner scanner = new Scanner(System.in);

    static void main() {
        // Show Welcome Message
        showTitle("Welcome to BKT Game");

        try {
            do {
                GameItem.showGameItems();

                GameItem userSelectedItem = null;
                var tryCount = 0;
                while(true) {
                    try {
                        var userItem = getUserSelectedItem();
                        userSelectedItem = GameItem.getItem(userItem);
                        break;
                    } catch (GameBusinessException e) {

                        if(e.isFatalError()) {
                            throw e;
                        }

                        if(++ tryCount == 3) {
                            throw new GameBusinessException("You exceed invalid input limit.", e, true);
                        }
                        System.out.println(e.getMessage());
                    }
                }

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
        } catch (GameBusinessException e) {
            System.out.println(e.getMessage());

            if(null != e.getCause()) {
                System.out.println("System got %s".formatted(e.getCause().getClass()));
            }
        } catch (Throwable e) {
            e.printStackTrace();
        } finally {
            // Show Final Message
            showTitle("Thank you!");
        }

    }

    private static int getUserSelectedItem() {
        var tryCount = 0;
        while (true) {
            try {
                var userItemInput = getUserInput("Select Item No. : ");
                System.out.println();
                return Integer.parseInt(userItemInput);
            } catch (NumberFormatException e) {
                if(++ tryCount == 3) {
                    throw new GameBusinessException("You miss three time for invalid input.", e, true);
                }
                System.out.println("Please enter valid digit.");
            }
        }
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
