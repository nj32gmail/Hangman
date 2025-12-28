package renderers;

import java.io.PrintStream;

import game.GameState;

public class GallowsRenderer implements Renderer {

    private static final String ANSI_ESCAPE_CLEAR = "\033[H\033[2J";
    private static final String ANSI_ESCAPE_COLOR_RESET = "\033[0m";
    private static final String ANSI_ESCAPE_COLOR_RED = "\033[31m";
    private static final String ANSI_ESCAPE_COLOR_GREEN = "\033[32m";

    private final PrintStream out;

    public GallowsRenderer(final PrintStream out) {
        this.out = out;
    }

    @Override
    public void render(final GameState gameState) {
        final int mistakeCount = gameState.getMistakeCount();
        final int mistakesLeft = gameState.getMistakesLeft();

        clearConsole();

        if (gameState.getMaxAttempts() == 6) {
            showGallows6Attempts(mistakeCount);
        }

        out.println("Отгадайте слово: " + gameState.getGuessedWord());
        out.println("Названные буквы: " + gameState.getFormattedUsedLetters());
        out.println("Попыток осталось: " + mistakesLeft);
    }

    private void showGallows6Attempts(final int mistakeCount) {
        out.println("______");
        out.println("| /  |");

        if (mistakeCount > 0) {
            out.println("|/   O");
        } else {
            out.println("|/");
        }

        if (mistakeCount > 3) {
            out.println("|   -|-");
        } else if (mistakeCount > 2) {
            out.println("|   -|");
        } else if (mistakeCount > 1) {
            out.println("|    | ");
        } else {
            out.println("|");
        }

        if (mistakeCount > 5) {
            out.println("|   / \\");
        } else if (mistakeCount > 4) {
            out.println("|   /");
        } else {
            out.println("|");
        }

        out.println("|");
        out.println("|________");
    }

    @Override
    public void showWin(final GameState gameState) {
        setColorGreen();
        out.println("");
        out.println("Победа!");
        out.println("Загаданное слово: " + gameState.getSecretWord());
        out.println("");
        resetColor();
    }

    @Override
    public void showLose(final GameState gameState) {
        setColorRed();
        out.println("");
        out.println("Вы проиграли!");
        out.println("Загаданное слово было: " + gameState.getSecretWord());
        out.println("");
        resetColor();
    }

    @Override
    public void showMessage(final String message) {
        out.println(message);
    }

    @Override
    public void showPrompt(final String prompt) {
        out.print(prompt);
        out.flush();
    }

    private void clearConsole() {
        out.print(ANSI_ESCAPE_CLEAR);
        out.flush();
    }

    private void setColorGreen() {
        out.print(ANSI_ESCAPE_COLOR_GREEN);
    }

    private void setColorRed() {
        out.print(ANSI_ESCAPE_COLOR_RED);
    }

    private void resetColor() {
        out.print(ANSI_ESCAPE_COLOR_RESET);
    }

}
