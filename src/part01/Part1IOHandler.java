
package part01;
import java.util.Scanner;

public final class Part1IOHandler extends IOHandler {
    private static final Scanner scanner = new Scanner(System.in);


    /* =========================================================================
     *  output methods (START)
       =========================================================================*/
    @Override 
    protected String input() {
    	return scanner.nextLine(); 
    }
    
    
    @Override 
    protected void print(String msg) {
    	System.out.print(msg);
    }
    
    
    @Override 
    protected void println(String msg) {
    	System.out.println(msg);
    }
    /* =========================================================================
     *  output methods (END)
       =========================================================================*/
    
    
}