package inputs;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;

public class ConsoleInputReader implements InputReader {

    private final BufferedReader reader;
    // Используем кодировку консоли, если она доступна, иначе UTF-8
    private final Charset consoleCharset = System.console() != null
            ? System.console().charset()
            : StandardCharsets.UTF_8;

    public ConsoleInputReader(final InputStream inputStream) {
        this.reader = new BufferedReader(new InputStreamReader(inputStream, consoleCharset));
    }

    @Override
    public String getInput() {
        try {
            return reader.readLine();
        } catch (final IOException e) {
            return null;
        }
    }

    @Override
    public Character getLetter() throws InputNullException {

        final String input = getInput();
        if (input == null) {
            throw new InputNullException();
        }

        if (input.length() == 1) {
            final char ch = input.charAt(0);

            // Проверяем, что символ является буквой любого алфавита
            if (Character.isLetter(ch)) {
                // Проверяем, что символ является русской буквой

                // TODO: предусмотреть режим работы с английскими словарями (отключить проверку
                // на русские буквы)
                if ((ch >= 'а' && ch <= 'я') || (ch >= 'А' && ch <= 'Я') || ch == 'ё' || ch == 'Ё') {
                    return input.charAt(0);
                }
            }
        }

        return null;

    }

}
