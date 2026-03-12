package part01;

import java.time.LocalDate;

public final class MyDateFormater {
	private static final int[] DAYS_IN_MONTH = {31,28,31,30,31,30,31,31,30,31,30,31};
	public static final String DATE_FORMAT = "(dd-MM-yyyy)";
	

    /* =========================================================
	 * 	Constructor (private to prevent anyone to create object 
	 *  of this class, I use this class only to parse date)
	 * ========================================================= */
    private MyDateFormater() {}

    
    /* =========================================================
	 * 	                    MAIN METHOD
	 * ========================================================= */
    public static LocalDate parse(String dateString) {
    	String input = dateString.trim();

    	validateFormat(input);

        int day   = parseInt(input, 0, 2);
        int month = parseInt(input, 3, 5);
        int year  = parseInt(input, 6, 10);

        validateValues(day, month, year);

        return LocalDate.of(year, month, day);
    }

    
    /* =========================================================
	 * 	                  FORMAT VALIDATION
	 * ========================================================= */
    private static void validateFormat(String dateString) {
        if (dateString == null) 
        	throw new IllegalArgumentException(MessageConfig.ERROR_NULL_DATE);

        if (dateString.length() != 10 || dateString.charAt(2) != '-' || dateString.charAt(5) != '-') 
        	throw new IllegalArgumentException(MessageConfig.ERROR_INVALID_DATE);

        for (int i = 0; i < dateString.length(); i++) {
            if (i == 2 || i == 5) continue;

            if (!Character.isDigit(dateString.charAt(i))) 
            	throw new IllegalArgumentException(MessageConfig.ERROR_INVALID_CHARS);
        }
    }

    
    /* =========================================================
	 * 	                  VALUE VALIDATION
	 * ========================================================= */
    private static void validateValues(int day, int month, int year) {
        if (year <= 0) throw new IllegalArgumentException(MessageConfig.ERROR_INVALID_YEAR);

        if (month < 1 || month > 12) 
        	throw new IllegalArgumentException(MessageConfig.ERROR_INVALID_MONTH);

        int maxDay = daysInMonth(month, year);

        if (day < 1 || day > maxDay) 
        	throw new IllegalArgumentException(MessageConfig.ERROR_INVALID_DAY);
    }


    /* =========================================================
	 * 	  calcutes number of days in particular month
	 * ========================================================= */
    private static int daysInMonth(int month, int year) {
    	int maxDay = DAYS_IN_MONTH[month - 1];
    	if (month == 2 && isLeapYear(year)) maxDay = 29;
        return maxDay;
    }

    
    /* =========================================================
	 * 	  calculates is passed year as argument leap or not
	 * ========================================================= */
    private static boolean isLeapYear(int year) {
        return (year % 4 == 0 && year % 100 != 0) || (year % 400 == 0);
    }
    

    /* =========================================================
	 * 	  util method to make code more readable
	 * ========================================================= */
    private static int parseInt(String s, int start, int end) {
        return Integer.parseInt(s.substring(start, end));
    }

    
}