package com.jdc.basic;

public enum GameItem  {
    Captain {
        @Override
        public String fight(GameItem other) {
            return switch (other) {
                case Captain -> "Draw!";
                case Tiger -> "You loose!";
                case Gun -> "You win!";
            };
        }
    }, Tiger {
        @Override
        public String fight(GameItem other) {
            return switch (other) {
                case Captain -> "You win!";
                case Tiger -> "Draw!";
                case Gun -> "You loose!";
            };
        }
    }, Gun {
        @Override
        public String fight(GameItem other) {
            return switch (other) {
                case Captain -> "You loose!";
                case Tiger -> "You win!";
                case Gun -> "Draw!";
            };
        }
    };

    public abstract String fight(GameItem other);

    public static void showGameItems() {
        System.out.println("\nPlease select one Item.");
        System.out.println();
        for (var item : values()) {
            System.out.println("%d. %s".formatted(item.ordinal() + 1, item.name()));
        }
    }

    public static GameItem getItem(int itemNumber) {
        return switch (itemNumber) {
            case 1 -> Captain;
            case 2 -> Tiger;
            case 3 -> Gun;
            default -> throw new GameBusinessException("Invalid item id. Please enter 1, 2 or 3.");
        };
    }
}
