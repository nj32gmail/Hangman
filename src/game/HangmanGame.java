package game;


import inputs.InputNullException;
import inputs.InputReader;
import renderers.Renderer;
import words.WordsProvider;

public class HangmanGame {
    private static final int MAX_ATTEMPTS = 6;

    private final WordsProvider wordsProvider;
    private final Renderer renderer;
    private final InputReader reader;
    private String secretWord;
    private GameState gameState;

    public HangmanGame(final WordsProvider wordsProvider, final Renderer renderer, final InputReader reader) {
        this.wordsProvider = wordsProvider;
        this.renderer = renderer;
        this.reader = reader;
    }

    public void start() throws InputNullException {
        secretWord = wordsProvider.getWord();
        gameState = new GameState(secretWord, MAX_ATTEMPTS);

        renderer.render(gameState);

        Character newLetter;
        while (true) {
            renderer.showPrompt("Введите букву: ");
            newLetter = reader.getLetter();

            if (newLetter == null) {
                renderer.showMessage("Ошибка. Вводите, пожалуйста, одну русскую букву!");
                continue;
            }

            gameState.tryLetter(newLetter);

            renderer.render(gameState);

            if (gameState.isWon()) {
                renderer.showWin(gameState);
                break;
            }

            if (gameState.isLost()) {
                renderer.showLose(gameState);
                break;
            }

        }
    }

}
