

import game.HangmanGame;
import inputs.ConsoleInputReader;
import inputs.InputNullException;
import inputs.InputReader;
import menus.StartMenu;
import menus.StartMenuItemEnum;
import renderers.GallowsRenderer;
import renderers.Renderer;
import words.FileWordsProvider;
import words.WordsProvider;
import words.DictionaryReadException;

public class Main {
    private static final String DICTIONARY_FILENAME = "words.txt";

    private final InputReader reader = new ConsoleInputReader(System.in);
    private final StartMenu menu = new StartMenu(reader);
    private final Renderer renderer = new GallowsRenderer(System.out);
    private WordsProvider wordsProvider;
    private HangmanGame game;

    void run(String dictionaryFilename) {
        try {
            wordsProvider = new FileWordsProvider(dictionaryFilename);
            game = new HangmanGame(wordsProvider, renderer, reader);

            StartMenuItemEnum choice;
            while (true) {
                choice = menu.getChoice();

                if (choice == null || choice == StartMenuItemEnum.EXIT) {
                    break;
                }

                if (choice == StartMenuItemEnum.NEW_GAME) {
                    game.start();
                }
            }

        } catch (final InputNullException e) {
            renderer.showMessage("\nИгра прервана. До свидания!");
            return;

        } catch (final DictionaryReadException e) {
            renderer.showMessage("\n" +
                    "\nОшибка чтения файла слов (" + dictionaryFilename + "). " +
                    "\nПроверьте, пожалуйста, наличие файла и его доступность для чтения. " +
                    "\nИгра прервана. До свидания!");
            return;
        }

    }

    public static void main(final String[] args) {
        new Main().run(DICTIONARY_FILENAME);
    }

}
