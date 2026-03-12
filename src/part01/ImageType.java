package part01;

public enum ImageType {
	/* ===============
	 * 	 Enum Values
	 * =============== */
	ASTRONOMY("Photography or imaging of astronomical objects, celestial events, or areas of the night sky."),
	ARCHITECTURE("Focuses on the capture of images that accurately represent the design and feel of buildings."),
	SPORT("Covers all types of sports and can be considered a branch of photojournalism."),
	LANDSCAPE("The study of the textured surface of the Earth and features images of natural scenes."),
	PORTRAIT("Images of a person or a group of people where the face and facial features are predominant."),
	NATURE("Focused on elements of the outdoors including sky, water, and land, or the flora and fauna."),
	AERIAL("Images taken from an aircraft or other airborne platforms."),
	FOOD("Captures everything related to food, from fresh ingredients and plated dishes to the cooking process."),
	OTHER("Covers just about any other type of image and photography genre.");
	
	
	/* =================================================
	 * 	Field that contains description for enamuration
	 * ================================================= */
	private final String description;
	
	
	 /* ===================
	  * 	Constructor 
	  * =================== */
	private ImageType(String description) {
		this.description = description;
	}
	
	
	
	/* =================
	 * 	    GETTERS
	 * ================= */
	public String getDescription() {
		return this.description;
	}
	
	/* ================================================================================
	 *   example: AERIAL - Images taken from an aircraft or other airborne platforms.
	   ================================================================================*/
	public String getDisplayName() {
	    return name() + " - " + description;
	}
	
	/* ================================================================================
	 *   get availible types
	   ================================================================================*/
	public static String getTypes() {
	    StringBuilder sb = new StringBuilder();

	    for (ImageType type : values()) sb.append(type).append(" ");

	    return sb.toString();
	}
	
	
	/* ================================================================================
	 *  to read user input from console
	   ================================================================================*/
	public static ImageType fromString(String value) {
	    if (value == null) throw new IllegalArgumentException(MessageConfig.ERROR_NULL_TYPE);
	    
	    for (ImageType type : values()) if (type.name().equalsIgnoreCase(value.trim())) return type;

	    throw new IllegalArgumentException(String.format("Unknown image type: %s \nAllowed image type [%s]: ", ImageType.getTypes()));
	}
	
	
}
