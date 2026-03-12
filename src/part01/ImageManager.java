package part01;

import java.time.LocalDate;
import java.util.ArrayList;

public class ImageManager {
	private ArrayList<ImageRecord> images;  // Defined field ImageRecor storing
	

	/* ===========================
	 * 			Constructor 
	 * =========================== */
	public ImageManager() {
		this.images = new ArrayList<ImageRecord>();
	}
	

	/* =================================
	 *           MAIN METHODS
	 * =========================================================================
	 *  adds a reference to an ImageRecord object to the collection
	 *  Not allowed images:
	 *  - null
	 *  - duplicate id (ID uniqueness guaranteed by ImageFactory auto-increment but object can still be created out of factory)
	 *  - same reference
	 *  - same filename
	   =========================================================================*/
	public void addImage(ImageRecord newImage) {
	    if (isNull(newImage)) throw new IllegalArgumentException(MessageConfig.ERROR_NULL_IMAGE);
	    
	    for (int i = 0; i < images.size(); i++) {
	    	if (isDuplicateId(newImage, i)) throw new IllegalArgumentException(MessageConfig.ERROR_DUPLICATE_ID);
	    	if (isDuplicateReference(newImage, i)) throw new IllegalArgumentException(MessageConfig.ERROR_DUPLICATE_REFERENCE);
	    	if (isDuplicateThumbnail(newImage, i)) throw new IllegalArgumentException(MessageConfig.ERROR_DUPLICATE_THUMBNAIL);
	    }
	    
	    images.add(newImage);
	}
	

	/* =========================================================================
	 *  returns a reference to an ImageRecord object (identified by id) or null
	   =========================================================================*/
	public ImageRecord searchId(int id) {
        for (ImageRecord image : images) if (image.getId() == id) return image;
		return null;
	}


	/* =========================================================================
	 *  returns a reference to an ImageAlbum instance for images
		with title containing the target title 
	   =========================================================================*/
	public ImageAlbum searchTitle(String str) {
		if (str == null) throw new IllegalArgumentException(MessageConfig.ERROR_EMPTY_TITLE);
		
        ArrayList<ImageRecord> foundImages = new ArrayList<ImageRecord>();
        
        for (ImageRecord image : images) {
            String currentTitle = image.getTitle();
            
            if (containsValueOf(currentTitle, str)) foundImages.add(image);  
        }
        
        return new ImageAlbum(foundImages);
    }
	

	/* =========================================================================
	 *  returns a reference to an ImageAlbum instance
		for images with description containing the target descripton 
	   =========================================================================*/
	public ImageAlbum searchDescription(String str) {
		if (str == null) throw new IllegalArgumentException(MessageConfig.ERROR_EMPTY_DESCRIPTION);
		
        ArrayList<ImageRecord> foundImages = new ArrayList<ImageRecord>();
        
        for (ImageRecord image : images) {
            String currentDescription = image.getDescription();
            
            if (containsValueOf(currentDescription, str)) foundImages.add(image);
        }
        
        return new ImageAlbum(foundImages);
    }
	

	/* =========================================================================
	 *  returns a reference to an ImageAlbum instance for
		images which match type
	   =========================================================================*/
	public ImageAlbum searchGenre(ImageType type) {
		if (type == null) throw new IllegalArgumentException(MessageConfig.ERROR_NULL_TYPE);
		
        ArrayList<ImageRecord> results = new ArrayList<ImageRecord>();
        
        for (ImageRecord image : images) {
            if (image.getGenre() == type) results.add(image);
        }
        
        return new ImageAlbum(results);
    }
	

	/* =========================================================================
	 *  returns an ImageAlbum for images taken between start and end dates
	   =========================================================================*/
	public ImageAlbum searchDates(LocalDate start, LocalDate end) {
	    if (start == null && end == null) return getAllImages();

	    LocalDate[] range = normaliseDateRange(start, end);
	    ArrayList<ImageRecord> sorted = getAllImagesSorted();

	    return new ImageAlbum(collectRange(sorted, range[0], range[1]));
	}
	

	/* =========================================================================
	 *  returns a reference to an ImageAlbum instance for all images managed
		by an ImageManager object
	   =========================================================================*/
	public ImageAlbum getAllImages() {
        ArrayList<ImageRecord> allImages = new ArrayList<ImageRecord>();
        
        for (ImageRecord image : images) allImages.add(image);
        
        return new ImageAlbum(allImages);
    }
	
	
	
	/* =================================
	 *   Utill methods for validation
     * =========================================================================
	 *  method to check whether ImageRecord is null
	   =========================================================================*/
	private boolean isNull(ImageRecord image) {
		return image == null;
	}
	

	/* =========================================================================
	 *  method to check whether Image already exists in collection
	   =========================================================================*/
	private boolean isDuplicateId(ImageRecord image, int index) {
		return image.getId() == images.get(index).getId();
	}
	

	/* =========================================================================
	 *  custom method to compare Strings
	   =========================================================================*/
	private boolean containsValueOf(String source, String value) {
        if (source == null || value == null) return false;
        return source.toLowerCase().contains(value.toLowerCase());
    }
	

	/* =========================================================================
	 *  method to check whether the exact same object reference already exists
	   =========================================================================*/
	private boolean isDuplicateReference(ImageRecord image, int index) {
	    return images.get(index) == image;
	}
	
	
	/* =========================================================================
	 *  method to check whether an image with the same thumbnail filename
	 *  already exists as all filesystem forbid files wtih the same filename
	   =========================================================================*/
	private boolean isDuplicateThumbnail(ImageRecord image, int index) {
	    return images.get(index).getThumbnail().equalsIgnoreCase(image.getThumbnail());
	}
	


	/* =========================================================================
	 *  swaps start and end if start is after end
	   =========================================================================*/
	private LocalDate[] normaliseDateRange(LocalDate start, LocalDate end) {
	    if (start != null && end != null && start.isAfter(end)) {
	        return new LocalDate[]{ end, start };
	    }
	    return new LocalDate[]{ start, end };
	}


	/* =========================================================================
	 *  collects all images within the date range from a sorted list
	 *  entry point found via binary search, then linear scan to end boundary
	   =========================================================================*/
	private ArrayList<ImageRecord> collectRange(ArrayList<ImageRecord> sorted, LocalDate start, LocalDate end) {
	    ArrayList<ImageRecord> result = new ArrayList<ImageRecord>();

	    int startIndex = start != null ? MyDateSearcher.findStartIndex(sorted, start) : 0;

	    for (int i = startIndex; i < sorted.size(); i++) {
	        if (isAfterEnd(sorted.get(i).getDateTaken(), end)) break;
	        result.add(sorted.get(i));
	    }

	    return result;
	}

	
	/* =========================================================================
	 *  checks whether a date exceeds the end boundary of the range
	   =========================================================================*/
	private boolean isAfterEnd(LocalDate date, LocalDate end) {
	    return end != null && date.isAfter(end);
	}


	/* =========================================================================
	 *  returns all images sorted by date — entry point for date range search
	   =========================================================================*/
	private ArrayList<ImageRecord> getAllImagesSorted() {
	    ArrayList<ImageRecord> all = new ArrayList<ImageRecord>();
	    for (int i = 0; i < images.size(); i++) all.add(images.get(i));
	    return MySorter.sortByDate(all);
	}
}
