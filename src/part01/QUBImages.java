package part01;

public class QUBImages extends AbstractQUBApp {
	

	/* =================================================
	 *   Constructor 
	 *  (to pass to parent class appropriate IOHandler)
	 * =================================================*/
    private QUBImages() { 
    	super(new Part1IOHandler()); 
    }
    

	/* =================================
	 *           MAIN METHODS
	 * =================================*/
    public static void main(String[] args) { 
    	QUBImages firstPartApplicationRunner = new QUBImages();
    	firstPartApplicationRunner.run();
    }
}