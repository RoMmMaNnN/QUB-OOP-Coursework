package part01;

import java.util.ArrayList;

public class ImageAlbum {
    private ArrayList<ImageRecord> album;
    private int currentIndex;

    
	/* ===========================
	 * 	       Constructor 
	 * =========================== */
    public ImageAlbum(ArrayList<ImageRecord> images) {
    	if (images == null) throw new IllegalArgumentException(MessageConfig.ERROR_NULL_IMAGE);
        this.currentIndex = -1;
        this.album = MySorter.sortByDate(images);
    }

    /* ===========================
     *  used for pages numaration 
       =========================== */
	public int getCurrentIndex() {
		return this.currentIndex + 1;
	}

    
	/* =================================
	 *           MAIN METHODS
	 * =========================================================================
	 *  returns a reference to an ImageRecod instance – the first 
	 *  or ‘earliest’ image in an ImageAlbum 
	 *  or null if there are no images in the album
	   =========================================================================*/
    public ImageRecord getFirst() {
        if (isEmptyAlbum()) return null;
        return album.get(this.currentIndex = 0);
    }


	/* =========================================================================
	 *  returns a reference to an ImageRecord instance – the image ‘next’ 
	 *  to the last image accessed – or null if no images in the album 
	 *  or no ‘next’ image exists or no images previously accessed
	   =========================================================================*/
    public ImageRecord getNext() {
        if (isEmptyAlbum() || currentIndex == -1) return null;
        if (isIndexOutOfBounds(++currentIndex)) return null;
        return album.get(currentIndex);
    }
    

	/* =========================================================================
	 *  returns a reference to an ImageRecord instance – the image ‘previous’
	 *  to the last image accessed - or null if no images in the album 
	 *  or no ‘previous’ image exists or no images previously accessed
	   =========================================================================*/
    public ImageRecord getPrevious() {
        if (isEmptyAlbum() || currentIndex == -1) return null;
        if (isIndexOutOfBounds(--currentIndex)) return null;
        return album.get(currentIndex);
    }


    /* =================================

	 *   Utill methods for validation
     * =========================================================================
	 *  method to check Album emptyness
	   =========================================================================*/
	private boolean isEmptyAlbum() {
	    return album.size() == 0;
	}
	
	
	/* =========================================================================
	 *  method to check whether index is not beyond Album
	   =========================================================================*/
	private boolean isIndexOutOfBounds(int index) {
		return index < 0 || index >= album.size();
	}


}
