package part01;

import java.time.LocalDate;

public class ImageRecord {
	/* =========================================
	 *  Defined constants for class flexibility
	 * ========================================= */
	private static final int MIN_TITLE_LENGTH = 3;
	private static final int MIN_DESCRIPTION_LENGTH = 5;
	

	/* =============================
	 *   Fields for class instance
	 * ============================= */
	private final int id;        // finalized to prevent id changing (id obtained from ImageManager by auto incrementation so its initially unique)
	private String title;
	private String description;
	private ImageType genre;
	private LocalDate dateTaken; // Used LocalDate instead String to make strict types
	private String thumbnail;
	

	/* ==========================================
	 *   Constructor (consumes only valid data)
	 * ========================================== */
	public ImageRecord(int id, String title, String description, ImageType genre, LocalDate dateTaken, String thumbnail)  {
		validateID(id);
        validateTitle(title);
        validateDescription(description);
        validateGenre(genre);
        validateDate(dateTaken);
        validateThumbnail(thumbnail);
        
		this.id = id;
		this.title = title.trim();
		this.description = description.trim();
		this.genre = genre;
		this.dateTaken = dateTaken;
		this.thumbnail = thumbnail.trim();
	}


	/* =============================
	 *           Getters
	 * ============================= */
	public int getId() {
		return id;
	}

	public String getTitle() {
		return title;
	}

	public String getDescription() {
		return description;
	}

	public ImageType getGenre() {
		return genre;
	}

	public LocalDate getDateTaken() {
		return dateTaken;
	}

	public String getThumbnail() {
		return thumbnail;
	}
	
	public static int getMinTitleLength() {
		return MIN_TITLE_LENGTH;
	}
	
	public static int getMinDescriptionLength() {
		return MIN_DESCRIPTION_LENGTH;
	}


	/* =============================
	 *       Setters (validates)
	 * ============================= */
	public void setTitle(String title)  {
        validateTitle(title);
		this.title = title.trim();
	}

	public void setDescription(String description) {
        validateDescription(description);
		this.description = description.trim();
	}

	public void setGenre(ImageType genre) {
        validateGenre(genre);
		this.genre = genre;
	}

	public void setDateTaken(LocalDate dateTaken) {
        validateDate(dateTaken);
		this.dateTaken = dateTaken;
	}

	public void setThumbnail(String thumbnail) {
        validateThumbnail(thumbnail);				
		this.thumbnail = thumbnail.trim();
	}


	/* =================================
	 *   Methods for fields validation
	 * =========================================================================
	 *  prevents negative or equal to zero IDs
	   =========================================================================*/
	private void validateID(int id) {
		if (id <= 0) throw new IllegalArgumentException(MessageConfig.ERROR_INVALID_ID);
	}
	

	/* =========================================================================
	 *  prevents empty, null or short Titles
	   =========================================================================*/
	private void validateTitle(String title) {
		if (isEmptyString(title)) 
			throw new IllegalArgumentException(MessageConfig.ERROR_EMPTY_TITLE);
		
		if (title.trim().length() < MIN_TITLE_LENGTH) 
			throw new IllegalArgumentException(MessageConfig.ERROR_SHORT_TITLE);
	}

	
	/* =========================================================================
	 *  prevents empty, null or short Descriprion
	   =========================================================================*/
	private void validateDescription(String description) {
		if (isEmptyString(description)) 
			throw new IllegalArgumentException(MessageConfig.ERROR_EMPTY_DESCRIPTION);
		
		if (description.trim().length() < MIN_DESCRIPTION_LENGTH) 
			throw new IllegalArgumentException(MessageConfig.ERROR_SHORT_DESCRIPTION);
	}

	
	/* =========================================================================
	 *  prevents null Genre
	   =========================================================================*/
	private void validateGenre(ImageType genre) {
		if (genre == null) throw new IllegalArgumentException(MessageConfig.ERROR_NULL_TYPE);
	}


	/* =========================================================================
	 *  prevents null or future taken Date (too old images are possible)
	   =========================================================================*/
	private void validateDate(LocalDate dateTaken) {
		if (dateTaken == null) 
			throw new IllegalArgumentException(MessageConfig.ERROR_NULL_DATE);
		
		if (isFutureDate(dateTaken)) 
			throw new IllegalArgumentException(MessageConfig.ERROR_FUTURE_DATE);
	}


	/* =========================================================================
	 *  prevents empty, null thumbnails without 
	 *  or with not allowed extensions
	   =========================================================================*/
	private void validateThumbnail(String thumbnail) {
		if (isEmptyString(thumbnail)) 
			throw new IllegalArgumentException(MessageConfig.ERROR_NULL_THUMBNAIL);
		
		if (!ThumbnailValidator.hasFileExtension(thumbnail)) 
			throw new IllegalArgumentException(MessageConfig.ERROR_NO_EXTENSION);
		
	    if (!ThumbnailValidator.isAllowedExtension(thumbnail)) throw new IllegalArgumentException(MessageConfig.ERROR_INVALID_EXTENSION);
	}

	/* ==================================
	 *   UTIL METHODS FOR VALIDATIONS 
     * =========================================================================
	 *  method to check String emptyness
	   =========================================================================*/
	private boolean isEmptyString(String str) {
		return str == null || str.trim().isEmpty();
	}
	

	/* =========================================================================
	 *  method to check whether date is in future
	   =========================================================================*/
	private boolean isFutureDate(LocalDate dateTaken) {
		return dateTaken.isAfter(LocalDate.now());
	}
	

	/* =================================
	 *          OUTPUT METHODS 
	 * =========================================================================
	 *  returns a formatted table row string for display in UI tables
	   =========================================================================*/
	public String toTableRow() {
	    return String.format(
	        "│ %-" + TableConfig.COL_ID          + "d │ " +
	        "%-"   + TableConfig.COL_TITLE       + "s │ " +
	        "%-"   + TableConfig.COL_DESCRIPTION + "s │ " +
	        "%-"   + TableConfig.COL_GENRE       + "s │ " +
	        "%-"   + TableConfig.COL_DATE        + "s │ " +
	        "%-"   + TableConfig.COL_THUMBNAIL   + "s │",
	        id, title, description, genre, dateTaken, thumbnail
	    );
	}


	/* =========================================================================
	 *  returns a concise plain-text summary of this record
	   =========================================================================*/
	@Override
	public String toString() {
	    return "[" + id + "] " + title + " (" + genre + ", " + dateTaken + ")";
	}
}
