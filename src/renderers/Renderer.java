package renderers;

import game.GameState;

public interface Renderer {
    void render(GameState gameState);

    void showWin(GameState gameState);

    void showLose(GameState gameState);

    void showPrompt(String prompt);

    void showMessage(String message);
}
