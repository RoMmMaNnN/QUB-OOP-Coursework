package part02;

import console.Console;
import java.awt.*;

public final class ConsoleSetup {
    private ConsoleSetup() {}

    /* =========================================================================
     *  Reads the primary screen resolution and returns a Console
     *  sized to fill it, with the project colour scheme applied.
       =========================================================================*/
    public static Console createConsole() {
        Console console = new Console(true);
        console.setSize(ConsoleConfig.WINDOW_WIDTH, ConsoleConfig.WINDOW_HEIGHT);
        console.setVisible(true);
        console.setBgColour(ConsoleConfig.BG);
        console.setColour(ConsoleConfig.FG_NORMAL);
        console.setFont(new Font(ConsoleConfig.FONT_NAME, ConsoleConfig.FONT_STYLE, ConsoleConfig.FONT_SIZE));
        return console;
    }
    
    
}