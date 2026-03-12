package part01;

import java.util.ArrayList;

public final class MySorter {
	private MySorter() {}
	
	/* =========================================================================
	 *  usage in ImageAlbum to sort ArrayList by date (earliest first) 
	 *  I use selection sort despite we did not learn it on lectures yet
	 *  because I researched and think this approach allow to write clear enough sode
	 *  and techically bubble sort requires set() or remove() to swap elements 
	 *  when we are restricted use only get() size() and add(<T> element) methods
	 *  to interact with ArrayList
	 *  so method rebuilds the sorted list finding the earliest copy date and 
	 *  returns pointer on new ArrayList and old one should be collected by garbage collection
	   =========================================================================*/
	public static ArrayList<ImageRecord> sortByDate(ArrayList<ImageRecord> source) {
        ArrayList<ImageRecord> remaining = copyOf(source);
        ArrayList<ImageRecord> sorted    = new ArrayList<ImageRecord>();

        while (isNotComplete(sorted, source)) {
            int earliestIndex = findEarliestIndex(remaining);
            sorted.add(remaining.get(earliestIndex));
            remaining = extractFrom(remaining, earliestIndex);
        }

        return sorted;
    }


    /* =========================================================================
     *  finds index of the image with the earliest date in the list
       =========================================================================*/
    private static int findEarliestIndex(ArrayList<ImageRecord> list) {
        int earliestIndex = 0;

        for (int i = 1; i < list.size(); i++) {
            if (list.get(i).getDateTaken().isBefore(list.get(earliestIndex).getDateTaken())) {
                earliestIndex = i;
            }
        }

        return earliestIndex;
    }


    /* =========================================================================
     *  returns a new list with the element at the given index excluded
       =========================================================================*/
    private static ArrayList<ImageRecord> extractFrom(ArrayList<ImageRecord> source, int excludeIndex) {
        ArrayList<ImageRecord> result = new ArrayList<ImageRecord>();

        for (int i = 0; i < source.size(); i++) {
            if (i != excludeIndex) result.add(source.get(i));
        }

        return result;
    }


    /* =========================================================================
     *  returns a shallow copy of the source list
       =========================================================================*/
    private static ArrayList<ImageRecord> copyOf(ArrayList<ImageRecord> source) {
        ArrayList<ImageRecord> copy = new ArrayList<ImageRecord>();
        for (int i = 0; i < source.size(); i++) copy.add(source.get(i));
        return copy;
    }


    /* =========================================================================
     *  checks whether sorted list has collected all elements from source
       =========================================================================*/
    private static boolean isNotComplete(ArrayList<ImageRecord> sorted, ArrayList<ImageRecord> source) {
        return sorted.size() < source.size();
    }

}
