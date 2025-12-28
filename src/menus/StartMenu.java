package menus;

import inputs.InputReader;

public class StartMenu {
    private final InputReader reader;

    public StartMenu(final InputReader reader) {
        this.reader = reader;
    }

    void show() {
        System.out.println("");
        System.out.println("+===============+");
        System.out.println("| 1. Новая игра |");
        System.out.println("| 2. Выход      |");
        System.out.println("+===============+");
        System.out.println("");
        System.out.print("Выберите пункт меню: ");
    }

    public StartMenuItemEnum getChoice() {
        String input;

        while (true) {

            show();

            input = reader.getInput();
            if (input == null) {
                return null;
            }

            if (input.equals("1")) {
                return StartMenuItemEnum.NEW_GAME;

            } else if (input.equals("2")) {
                return StartMenuItemEnum.EXIT;

            } else {
                showError();
            }
        }
    }

    void showError() {
        System.out.println("Неверный выбор. Попробуйте снова.");
    }

}
