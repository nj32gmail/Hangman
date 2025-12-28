package words;

import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Random;

public class FileWordsProvider implements WordsProvider {
    private static final int WORD_LENGHT_MIN = 5;
    private final String fileName;
    private final ArrayList<String> words = new ArrayList<>();
    private final Random random = new Random();

    public FileWordsProvider(final String fileName) {
        this.fileName = fileName;
        readWords();
    }

    private void readWords() throws DictionaryReadException {
        try (final BufferedReader reader = new BufferedReader(
                new InputStreamReader(new FileInputStream(fileName), StandardCharsets.UTF_8))) {

            String line;
            while ((line = reader.readLine()) != null) {
                if (line.length() >= WORD_LENGHT_MIN) {
                    words.add(line.toLowerCase());
                }
            }

        } catch (final IOException e) {
            throw new DictionaryReadException(
                    "Не удалось прочитать слова из файла. Убедитесь, что файл существует и доступен для чтения. файл словаря: "
                            + fileName,
                    e);
        }
    }

    @Override
    public String getWord() {
        return words.get(random.nextInt(words.size()));
    }

}