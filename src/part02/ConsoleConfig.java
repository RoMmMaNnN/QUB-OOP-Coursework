package part02;

import java.awt.Color;
import java.awt.Font;

public final class ConsoleConfig {
    private ConsoleConfig() {}

    
    /* =========================================================================
     *  Named colour primitives  (no magic RGB numbers anywhere else)
       =========================================================================*/
    private static final Color DEEP_NAVY        = new Color(13,  17,  23);
    private static final Color SOFT_WHITE       = new Color(201, 209, 217);
    private static final Color AZURE_BLUE       = new Color(88,  166, 255);
    private static final Color GOLDEN_YELLOW    = new Color(255, 215,   0);
    private static final Color LEAF_GREEN       = new Color(63,  185,  80);
    private static final Color CRIMSON_RED      = new Color(248,  81,  73);
    private static final Color MUTED_GREY       = new Color(110, 118, 129);
    private static final Color GREEN = new Color(0,   255,  0);

    
    /* =========================================================================
     *  Semantic colour roles  (what the rest of the code uses)
       =========================================================================*/
    public static final Color BG         = DEEP_NAVY;
    public static final Color FG_NORMAL  = SOFT_WHITE;
    public static final Color FG_ACCENT  = AZURE_BLUE;
    public static final Color FG_HEADER  = GOLDEN_YELLOW;
    public static final Color FG_SUCCESS = LEAF_GREEN;
    public static final Color FG_ERROR   = CRIMSON_RED;
    public static final Color FG_DIM     = MUTED_GREY;
    public static final Color FG_BORDER  = GREEN;

    
    /* =========================================================================
     *  Font
       =========================================================================*/
    public static final String FONT_NAME  = "Courier New";
    public static final int    FONT_STYLE = Font.PLAIN;
    public static final int    FONT_SIZE  = 13;

    
    /* =========================================================================
     *  Thumbnail display size  (all images letterboxed to this)
       =========================================================================*/
    public static final int THUMB_W = 300;
    public static final int THUMB_H = 300;

    
    /* =========================================================================
     *  Typewriter timing  (milliseconds)
       =========================================================================*/
    public static final int TYPE_CHAR_DELAY_MS     = 3;
    public static final int TYPE_LINE_DELAY_MS     = 40;
    public static final int TYPE_SECTION_DELAY_MS  = 120;
    public static final int TYPE_ART_LINE_DELAY_MS = 24;
    public static final int TYPE_ROW_DELAY_MS      = 80;
    public static final int EXIT_DELAY_MS          = 5000;

    
    /* =========================================================================
     *  Menu box geometry
       =========================================================================*/
    public static final int MENU_INNER_WIDTH  = 50;   // dashes after "┌─── MENU "
    public static final int MENU_FOOTER_WIDTH = 59;   // dashes in footer "└───...┘"
    public static final int DIVIDER_WIDTH     = 70;
    public static final int SECTION_BREAK_LINES = 2;
    public static final int MENU_SIDE_GAP = 7;
    
    

    /* =========================================================================
     *  Window size
       =========================================================================*/
    public static final int WINDOW_WIDTH = 1750; 
    public static final int WINDOW_HEIGHT = 1000; 
    
    
}