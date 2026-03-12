package part02;

import console.Console;
import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import java.io.File;
import javax.imageio.ImageIO;
import javax.swing.ImageIcon;
import part01.*;

public final class Part2IOHandler extends IOHandler {
    private static final String IMAGES_PATH = "src/Images/";
    private final Console console;

    
    /* =========================================================================
     *  Constructor — receives a fully configured Console from ConsoleSetup
       =========================================================================*/
    public Part2IOHandler(Console console) {
        if (console == null) throw new IllegalArgumentException(MessageConfig.ERROR_INVALID_ARGUMENTS);
        this.console = console;
        printWelcome();
    }


    /* =========================================================================
     *  output methods (START)
       =========================================================================*/
    @Override 
    protected String input() {
    	return console.readLn(); 
    }
    
    
    @Override 
    protected void print(String msg) {
    	console.print(msg); 
    }
    
    
    @Override 
    protected void println(String msg) { 
    	console.println(msg); 
    }
    /* =========================================================================
     *  output methods (END)
       =========================================================================*/
    
    

    /* =========================================================================
     *  Welcome / Goodbye banners
       =========================================================================*/
    private void printWelcome() {
        sleep(ConsoleConfig.TYPE_SECTION_DELAY_MS);
        printArtBanner(ArtConfig.WELCOME_ART, ArtConfig.WELCOME_SUBTITLE, ConsoleConfig.FG_ACCENT);
        sectionBreak();
    }

    public void printGoodbye() {
        sectionBreak();
        printArtBanner(ArtConfig.GOODBYE_ART, ArtConfig.GOODBYE_SUBTITLE, ConsoleConfig.FG_SUCCESS);
        sleep(ConsoleConfig.EXIT_DELAY_MS);
    }

    /* =========================================================================
     *  boxed ASCII banner
       =========================================================================*/
    private void printArtBanner(String[] art, String subtitle, Color artColor) {
        int artWidth = 0;
        for (String line : art) {
            if (line.length() > artWidth) artWidth = line.length();
        }
        int boxWidth = artWidth + 4;

        color(ConsoleConfig.FG_BORDER); typeln("╔" + "═".repeat(boxWidth) + "╗");
        color(ConsoleConfig.FG_BORDER); typeln("║" + " ".repeat(boxWidth) + "║");

        for (String line : art) {
            int pad = artWidth - line.length();
            String paddedLine = pad > 0 ? line + " ".repeat(pad) : line;

            color(ConsoleConfig.FG_BORDER); print("║  ");
            color(artColor);              print(paddedLine);
            color(ConsoleConfig.FG_BORDER); println("  ║");
            sleep(ConsoleConfig.TYPE_ART_LINE_DELAY_MS);
        }

        color(ConsoleConfig.FG_BORDER); typeln("║" + " ".repeat(boxWidth) + "║");

        int pad = (boxWidth - subtitle.length()) / 2;
        color(ConsoleConfig.FG_BORDER); print("║");
        color(ConsoleConfig.FG_DIM);
        print(" ".repeat(pad) + subtitle + " ".repeat(boxWidth - pad - subtitle.length()));
        color(ConsoleConfig.FG_BORDER); println("║");

        color(ConsoleConfig.FG_BORDER); typeln("║" + " ".repeat(boxWidth) + "║");
        color(ConsoleConfig.FG_BORDER); typeln("╚" + "═".repeat(boxWidth) + "╝");
        sleep(ConsoleConfig.TYPE_SECTION_DELAY_MS);
    }

    /* =========================================================================
     *  Error output
       =========================================================================*/
    @Override
    public void printError(String message) {
        color(ConsoleConfig.FG_ERROR);
        println(MessageConfig.LABEL_ERROR_PREFIX + message);
        color(ConsoleConfig.FG_NORMAL);
        sleep(ConsoleConfig.TYPE_LINE_DELAY_MS);
    }

    
    /* =========================================================================
     *  table header
       =========================================================================*/
    @Override
    public void printTableHeader() {
        println("");
        color(ConsoleConfig.FG_BORDER); 
        typeln(TableConfig.TBL_TOP);
        printTableRow(TableConfig.TABLE_HEADER, ConsoleConfig.FG_HEADER);
        color(ConsoleConfig.FG_BORDER);
        typeln(TableConfig.TBL_MID);
        sleep(ConsoleConfig.TYPE_LINE_DELAY_MS);
    }

    
    /* =========================================================================
     *   table row + thumbnail
       =========================================================================*/
    @Override
    public void printImage(ImageRecord image) {
        printTableHeader();
        printImageRow(image);
        color(ConsoleConfig.FG_BORDER);
        typeln(TableConfig.TBL_BOT);
        println("");
        printThumbnail(image.getThumbnail());
        sleep(ConsoleConfig.TYPE_SECTION_DELAY_MS);
    }

    
    /* =========================================================================
     *  all images in album (single table, thumbnails below it)
       =========================================================================*/
    @Override
    public void printAllInAlbum(ImageAlbum album) {
        ImageRecord image = album.getFirst();
        boolean first = true;
        
        while (image != null) {
            if (!first) { color(ConsoleConfig.FG_BORDER); 
            println(TableConfig.TBL_ROW); }
            printImageRow(image);
            image = album.getNext();
            first = false;
            sleep(ConsoleConfig.TYPE_ROW_DELAY_MS);
        }
        
        color(ConsoleConfig.FG_BORDER); 
        typeln(TableConfig.TBL_BOT);
        println("");
        image = album.getFirst();
        
        while (image != null) {
            printThumbnail(image.getThumbnail());
            image = album.getNext();
        }
        
        sleep(ConsoleConfig.TYPE_SECTION_DELAY_MS);
    }

    
    /* =========================================================================
     *   current page
       =========================================================================*/
    @Override
    public void printCurrentPage(ImageAlbum album) {
        color(ConsoleConfig.FG_DIM);
        println(MessageConfig.LABEL_PAGE + album.getCurrentIndex() + MessageConfig.LABEL_PAGE_SUFFIX);
        sleep(ConsoleConfig.TYPE_LINE_DELAY_MS);
    }

    
    /* =========================================================================
     *   numbered options in a bordered box
       =========================================================================*/
    @Override
    public void displayMenu(Menu menu) {
        println("");
        color(ConsoleConfig.FG_BORDER);
        typeln(MessageConfig.LABEL_MENU_HEADER + "─".repeat(ConsoleConfig.MENU_INNER_WIDTH) + "┐");
        
        for (String line : menu.render().split("\n")) {
            if (line.trim().matches("\\[\\d+\\].*")) {
                color(ConsoleConfig.FG_BORDER);
                print(MessageConfig.LABEL_MENU_ITEM_L);
                color(ConsoleConfig.FG_ACCENT);
                print(line.trim().substring(0, 3));
                color(ConsoleConfig.FG_NORMAL);
                println(line.trim().substring(3));
            } else {
                color(ConsoleConfig.FG_BORDER);
                print(MessageConfig.LABEL_MENU_ITEM_L);
                color(ConsoleConfig.FG_HEADER);
                println(line);
            }
            
            sleep(ConsoleConfig.TYPE_CHAR_DELAY_MS * 3);
        }
        
        color(ConsoleConfig.FG_BORDER);
        typeln(MessageConfig.LABEL_MENU_FOOTER_L + "─".repeat(ConsoleConfig.MENU_FOOTER_WIDTH) + "┘");
        println("");
    }

    
    /* =========================================================================
     *  section divider
       =========================================================================*/
    public void printDivider(String label) {
        println("");
        color(ConsoleConfig.FG_BORDER);
        int w = ConsoleConfig.DIVIDER_WIDTH;
        
        if (label == null || label.isBlank()) {
            typeln(MessageConfig.LABEL_DIVIDER_CHAR.repeat(w));
        } else {
            int side = (w - label.length() - 2) / 2;
            typeln(MessageConfig.LABEL_DIVIDER_CHAR.repeat(Math.max(1, side)) + " " + label + " " + MessageConfig.LABEL_DIVIDER_CHAR.repeat(Math.max(1, w - side - label.length() - 2)));
        }
        
        println("");
        sleep(ConsoleConfig.TYPE_LINE_DELAY_MS);
    }

    
    /* =========================================================================
     *  Image data row
       =========================================================================*/
    private void printImageRow(ImageRecord img) {
        color(ConsoleConfig.FG_BORDER);  
        print("║ ");
        color(ConsoleConfig.FG_ACCENT);  
        print(String.format("%-" + TableConfig.COL_ID + "d", img.getId()));
        color(ConsoleConfig.FG_BORDER);  
        print(" ║ ");
        color(ConsoleConfig.FG_NORMAL);  
        print(String.format("%-" + TableConfig.COL_TITLE + "s", truncate(img.getTitle(), TableConfig.COL_TITLE)));
        color(ConsoleConfig.FG_BORDER);  
        print(" ║ ");
        color(ConsoleConfig.FG_DIM);     
        print(String.format("%-" + TableConfig.COL_DESCRIPTION + "s", truncate(img.getDescription(), TableConfig.COL_DESCRIPTION)));
        color(ConsoleConfig.FG_BORDER);  
        print(" ║ ");
        color(ConsoleConfig.FG_SUCCESS); 
        print(String.format("%-" + TableConfig.COL_GENRE + "s", img.getGenre()));
        color(ConsoleConfig.FG_BORDER);  
        print(" ║ ");
        color(ConsoleConfig.FG_NORMAL);  
        print(String.format("%-" + TableConfig.COL_DATE + "s", img.getDateTaken()));
        color(ConsoleConfig.FG_BORDER);  
        print(" ║ ");
        color(ConsoleConfig.FG_DIM);     
        print(String.format("%-" + TableConfig.COL_THUMBNAIL + "s", truncate(img.getThumbnail(), TableConfig.COL_THUMBNAIL)));
        color(ConsoleConfig.FG_BORDER);  
        println(" ║");
    }

    
    /* =========================================================================
     *  Header rows
       =========================================================================*/
    private void printTableRow(String[] cells, Color textColor) {
        color(ConsoleConfig.FG_BORDER); 
        print("║ ");
        color(textColor);               
        print(String.format("%-" + TableConfig.COL_ID + "s", cells[0]));
        color(ConsoleConfig.FG_BORDER); 
        print(" ║ ");
        color(textColor);               
        print(String.format("%-" + TableConfig.COL_TITLE + "s", cells[1]));
        color(ConsoleConfig.FG_BORDER); 
        print(" ║ ");
        color(textColor);               
        print(String.format("%-" + TableConfig.COL_DESCRIPTION + "s", cells[2]));
        color(ConsoleConfig.FG_BORDER); 
        print(" ║ ");
        color(textColor);               
        print(String.format("%-" + TableConfig.COL_GENRE + "s", cells[3]));
        color(ConsoleConfig.FG_BORDER); 
        print(" ║ ");
        color(textColor);               
        print(String.format("%-" + TableConfig.COL_DATE + "s", cells[4]));
        color(ConsoleConfig.FG_BORDER); 
        print(" ║ ");
        color(textColor);               
        print(String.format("%-" + TableConfig.COL_THUMBNAIL + "s", cells[5]));
        color(ConsoleConfig.FG_BORDER); 
        println(" ║");
    }
    

    /* =========================================================================
     *  Thumbnail letterboxed to fixed ConsoleConfig dimensions
       =========================================================================*/
    private void printThumbnail(String filename) {
        File file = new File(IMAGES_PATH + filename);
        if (!file.exists()) {
            printError(MessageConfig.ERROR_THUMBNAIL_NOT_FOUND + filename);
            return;
        }
        try {
            BufferedImage src = ImageIO.read(file);
            if (src == null) {
                printError(MessageConfig.ERROR_THUMBNAIL_NOT_FOUND + filename);
                return;
            }
            BufferedImage canvas = letterbox(src, ConsoleConfig.THUMB_W, ConsoleConfig.THUMB_H);

            // Фіксована ширина рамки в символах — підбери під свій шрифт
            // Courier New 13px: ~1 символ = 8px, тому 300px / 8 = ~37 символів
            final int BOX_CHARS = 37; // <-- підбери вручну якщо треба

            String label = " " + filename + " ";
            int dashes = BOX_CHARS - label.length() - 2; // -2 для "┌" і "┐"
            if (dashes < 0) dashes = 0;

            String topLine  = "  ┌─" + label + "─".repeat(dashes) + "┐";
            String botLine  = "  └" + "─".repeat(BOX_CHARS - 2) + "┘";

            color(ConsoleConfig.FG_DIM);
            println(topLine);
            console.println(new ImageIcon(canvas));
            println(botLine);

            sleep(ConsoleConfig.TYPE_LINE_DELAY_MS);
        } catch (Exception e) {
            printError(MessageConfig.ERROR_THUMBNAIL_NOT_FOUND + filename);
        }
    }
    

    /* =========================================================================
     *  scale to fit maxW × maxH, pad remainder with BG colour (letterbox)
       =========================================================================*/
    private BufferedImage letterbox(BufferedImage src, int maxW, int maxH) {
        double ratio = Math.min((double) maxW / src.getWidth(), (double) maxH / src.getHeight());
        int w = Math.max(1, (int)(src.getWidth()  * ratio));
        int h = Math.max(1, (int)(src.getHeight() * ratio));

        BufferedImage scaled = new BufferedImage(w, h, BufferedImage.TYPE_INT_RGB);
        Graphics2D gs = scaled.createGraphics();
        gs.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BICUBIC);
        gs.drawImage(src, 0, 0, w, h, null);
        gs.dispose();

        BufferedImage canvas = new BufferedImage(maxW, maxH, BufferedImage.TYPE_INT_RGB);
        Graphics2D gc = canvas.createGraphics();
        gc.setColor(ConsoleConfig.BG);
        gc.fillRect(0, 0, maxW, maxH);
        gc.drawImage(scaled, (maxW - w) / 2, (maxH - h) / 2, null);
        gc.dispose();
        return canvas;
    }

    
    
    /* =========================================================================
     *  helper methods
       =========================================================================*/
    private void typeln(String text) {
        for (char c : text.toCharArray()) {
            console.print(String.valueOf(c));
            sleep(ConsoleConfig.TYPE_CHAR_DELAY_MS);
        }
        console.println("");
    }

    private void color(Color c) {
    	console.setColour(c); 
    }

    private void sleep(int ms) {
        try { 
        	Thread.sleep(ms); 
        } catch (InterruptedException ignored) {}
    }

    private String truncate(String s, int max) {
        if (s == null) return "";
        return s.length() <= max ? s : s.substring(0, max - 1) + "…";
    }
    
    private void sectionBreak() {
        for (int i = 0; i < ConsoleConfig.SECTION_BREAK_LINES; i++) println("");
        sleep(ConsoleConfig.TYPE_SECTION_DELAY_MS);
    }
    
    
}