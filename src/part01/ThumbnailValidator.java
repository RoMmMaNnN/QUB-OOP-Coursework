package part01;

public final class ThumbnailValidator {
	private static final String[] ALLOWED_EXTENSIONS = { "jpg", "jpeg", "png" };

	private ThumbnailValidator() {}


	/* =========================================================================
	 *  checks whether a filename contains a valid file extension
	   =========================================================================*/
	public static boolean hasFileExtension(String filename) {
		if (!filename.contains(".")) return false;
		int dotIndex = filename.lastIndexOf('.');
		return dotIndex > 0 && dotIndex < filename.length() - 1;
	}


	/* =========================================================================
	 *  checks whether a filename's extension is in the allowed list
	   =========================================================================*/
	public static boolean isAllowedExtension(String thumbnail) {
		String extension = thumbnail.substring(thumbnail.lastIndexOf('.') + 1).toLowerCase();
		for (String allowed : ALLOWED_EXTENSIONS) {
			if (allowed.equals(extension)) return true;
		}
		return false;
	}


	/* =========================================================================
	 *  returns a comma-separated list of allowed extensions for display
	   =========================================================================*/
	public static String getAllowedExtensions() {
		return String.join(", ", ALLOWED_EXTENSIONS);
	}
}
