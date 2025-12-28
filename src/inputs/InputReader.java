package inputs;

public interface InputReader {

    String getInput();

    Character getLetter() throws InputNullException;

}