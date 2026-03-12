package part01;

public final class TableConfig {
    private TableConfig() {}
    

    /* =========================================================================
     *  Column widths 
       =========================================================================*/
    public static final int COL_ID          = 10;
    public static final int COL_TITLE       = 40;
    public static final int COL_DESCRIPTION = 75;
    public static final int COL_GENRE       = 15;
    public static final int COL_DATE        = 15;
    public static final int COL_THUMBNAIL   = 30;
    public static final int TABLE_WIDTH = COL_ID + COL_TITLE + COL_DESCRIPTION + COL_GENRE + COL_DATE + COL_THUMBNAIL + 19;

    
    /* =========================================================================
     *  Row format
       =========================================================================*/
    public static final String TABLE_FORMAT = "│ %-" + COL_ID + "s │ %-" + COL_TITLE + "s │ %-" + COL_DESCRIPTION + "s │ %-" + COL_GENRE + "s │ %-" + COL_DATE + "s │ %-" + COL_THUMBNAIL + "s │";
    public static final String[] TABLE_HEADER = {"ID", "Title", "Description", "Genre", "Date taken", "Thumbnail"};

    
    /* =========================================================================
     *  Border segments
       =========================================================================*/
    private static final int SEG_ID   = COL_ID           + 2;
    private static final int SEG_TTL  = COL_TITLE        + 2;
    private static final int SEG_DESC = COL_DESCRIPTION  + 2;
    private static final int SEG_GEN  = COL_GENRE        + 2;
    private static final int SEG_DT   = COL_DATE         + 2;
    private static final int SEG_THB  = COL_THUMBNAIL    + 2;

    
    /* =========================================================================
     *  Full border rows
       =========================================================================*/
    public static final String TBL_TOP = "╔" + "═".repeat(SEG_ID)   + "╦" + "═".repeat(SEG_TTL)  + "╦" + "═".repeat(SEG_DESC) + "╦" + "═".repeat(SEG_GEN)  + "╦" + "═".repeat(SEG_DT)   + "╦" + "═".repeat(SEG_THB)  + "╗";
    public static final String TBL_MID = "╠" + "═".repeat(SEG_ID)   + "╬" + "═".repeat(SEG_TTL)  + "╬" + "═".repeat(SEG_DESC) + "╬" + "═".repeat(SEG_GEN)  + "╬" + "═".repeat(SEG_DT)   + "╬" + "═".repeat(SEG_THB)  + "╣";
    public static final String TBL_BOT = "╚" + "═".repeat(SEG_ID)   + "╩" + "═".repeat(SEG_TTL)  + "╩" + "═".repeat(SEG_DESC) + "╩" + "═".repeat(SEG_GEN)  + "╩" + "═".repeat(SEG_DT)   + "╩" + "═".repeat(SEG_THB)  + "╝";
    public static final String TBL_ROW = "├" + "─".repeat(SEG_ID)   + "┼" + "─".repeat(SEG_TTL)  + "┼" + "─".repeat(SEG_DESC) + "┼" + "─".repeat(SEG_GEN)  + "┼" + "─".repeat(SEG_DT)   + "┼" + "─".repeat(SEG_THB)  + "┤";

    
    /* =========================================================================
     *  used by part01 console output
       =========================================================================*/
    public static final char   ROW_SEPARATOR = '─';
    public static final String TABLE_LINE    = String.valueOf(ROW_SEPARATOR).repeat(TABLE_WIDTH);


}

