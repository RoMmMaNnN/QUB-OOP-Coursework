package part01;

import java.util.ArrayList;
import java.time.LocalDate;

public final class MyDateSearcher {
	private MyDateSearcher() {}
	
	/* =========================================================================
	 *  binary search for index of ImageRecord by date 
	   =========================================================================*/
	public static int findStartIndex(ArrayList<ImageRecord> sorted, LocalDate targetDate) {
	    int start    = 0;
	    int end   = sorted.size() - 1;
	    int result = sorted.size();

	    while (start <= end) {
	        int pivot    = (start + end) / 2;
	        LocalDate date = sorted.get(pivot).getDateTaken();

	        if (!date.isBefore(targetDate)) {
	            result = pivot;
	            end   = pivot - 1;
	        } else {
	            start = pivot + 1;
	        }
	    }

	    return result;
	}
	
}
