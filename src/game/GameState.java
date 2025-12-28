package game;


import java.util.ArrayList;
import java.util.stream.Collectors;

public class GameState {
    private final String secretWord;
    private final int maxAttempts;
    private int mistakeCount = 0;
    private final ArrayList<Character> usedLetters = new ArrayList<>();
    private String guessedWord = "";

    public GameState(final String secretWord, final int maxAttempts) {
        this.secretWord = secretWord;
        this.maxAttempts = maxAttempts;

        for (int i = 0; i < secretWord.length(); i++) {
            guessedWord += "_";
        }
    }

    public void tryLetter(final Character letter) {
        if (letter == null) {
            return;
        }

        final Character lowerCaseLetter = Character.toLowerCase(letter);
        if (usedLetters.contains(lowerCaseLetter)) {
            return;
        }

        usedLetters.add(lowerCaseLetter);

        if (secretWord.toLowerCase().contains(lowerCaseLetter.toString())) {
            updateGuessedWord();
            return;
        }

        mistakeCount++;
    }

    private void updateGuessedWord() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < secretWord.length(); i++) {
            char secretChar = secretWord.charAt(i);
            if (usedLetters.contains(secretChar)) {
                sb.append(secretChar);
            } else {
                sb.append("_");
            }
        }
        guessedWord = sb.toString();
    }

    public String getGuessedWord() {
        return guessedWord;
    }

    public String getFormattedUsedLetters() {
        return String.join(", ",
                usedLetters.stream()
                        .map(String::valueOf)
                        .collect(Collectors.toList()));
    }

    public int getMaxAttempts() {
        return maxAttempts;
    }

    public int getMistakeCount() {
        return mistakeCount;
    }

    public int getMistakesLeft() {
        return maxAttempts - mistakeCount;
    }

    public boolean isWon() {
        return secretWord.toLowerCase().equals(guessedWord.toLowerCase());
    }

    public boolean isLost() {
        return mistakeCount >= maxAttempts;
    }

    public String getSecretWord() {
        return secretWord;
    }

}
