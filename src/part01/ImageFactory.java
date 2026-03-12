package part01;

import java.time.LocalDate;

public final class ImageFactory {
	private static int imageCounter = 0;   // Defined field for IDs auto incrementing
	
	/* ===========================
     * Default image data
     * =========================== */
	private static final Object[][] DEFAULT_IMAGES = {
		    { "Andromeda Galaxy",  "Image of the Andromeda galaxy.",                  ImageType.ASTRONOMY,     "01-01-2023", "Andromeda.png"    },
		    { "Lanyon QUB",        "An image of the QUB Lanyon building.",            ImageType.ARCHITECTURE,  "01-02-2023", "LanyonQUB.png"    },
		    { "Kermit Plays Golf", "An image of Kermit the frog playing golf.",       ImageType.SPORT,         "01-03-2023", "KermitGolf.png"   },
		    { "Mourne Mountains",  "A panoramic view of the Mourne mountains.",       ImageType.LANDSCAPE,     "01-04-2023", "Mournes.png"      },
		    { "Homer Simpson",     "Homer Simpson - A portrait of the man.",          ImageType.PORTRAIT,      "01-03-2023", "Homer.png"        },
		    { "Red Kite",          "A Red Kite bird of prey in flight.",              ImageType.NATURE,        "01-04-2023", "RedKite.png"      },
		    { "Central Park",      "An overhead view of Central Park New York USA.",  ImageType.AERIAL,        "01-05-2023", "CentralPark.png"  },
		    { "Apples",            "A bunch of apples.",                              ImageType.FOOD,          "01-06-2023", "Apples.png"       },
		    { "Programming Meme",  "A Chat GPT programming meme.",                    ImageType.OTHER,         "01-07-2023", "ChatGPT.png"      }
		};


	/* =========================================================================
	 *  creates safely and returns new ImageRecord
	   =========================================================================*/
	public static ImageRecord create(String title, String description, ImageType genre, LocalDate dateTaken, String thumbnail) {
		try {
			ImageRecord image = new ImageRecord(++ imageCounter, title, description, genre, dateTaken, thumbnail);
			return image;
		} catch (IllegalArgumentException e) {
			imageCounter --;
			return null;
		}
	}
	

	/* =========================================================================
	 *  loads default ImageRecord through Imagemanager
	   =========================================================================*/
	public static void loadDefault(ImageManager manager) {
		for (int i = 0; i < DEFAULT_IMAGES.length; i++) {
			String title = (String) DEFAULT_IMAGES[i][0];
			String description = (String) DEFAULT_IMAGES[i][1];
			ImageType type = (ImageType) DEFAULT_IMAGES[i][2];
			LocalDate dateTaken = MyDateFormater.parse((String) DEFAULT_IMAGES[i][3]);
			String thumbnail = (String) DEFAULT_IMAGES[i][4];
			try {
	        	ImageRecord image = create( title, description, type, dateTaken, thumbnail);
	        	if (image != null) manager.addImage(image);
			} catch (Exception e) {
				System.out.println(e.getMessage());
			}
		}
    }
	
}
