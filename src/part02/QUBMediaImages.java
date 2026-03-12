package part02;
import part01.AbstractQUBApp;

public class QUBMediaImages extends AbstractQUBApp {

	
	/* =================================================
	 *   Constructor 
	 *  (to pass to parent class appropriate IOHandler)
	 * =================================================*/
	private QUBMediaImages() {
        super(new Part2IOHandler(ConsoleSetup.createConsole()));
    }
    

    public static void main(String[] a) {
    	QUBMediaImages secondPartApplicationRunner = new QUBMediaImages(); 
    	secondPartApplicationRunner.run();
    }
    
    
}