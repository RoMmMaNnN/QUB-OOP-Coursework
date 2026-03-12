<<<<<<< HEAD
# Queen-s_University_Belfast
I will collect here projects for university
=======
# CSC1029 – Object Oriented Programming  
## Individual Project: Photo Management System  
**Queen's University Belfast | Year 1**

---

## Overview

A two-part Java console application for managing a collection of photographic image records. The system allows users to add images, search by multiple criteria, and browse results through a paginated album interface.

---

## Project Structure

```
src/
├── part01/          # Core application (standard Java I/O)
└── part02/          # Enhanced application (Console GUI with colours and images)
```

### Part 1 – `QUBImages`

The core application, implemented under `part01`, uses only `Scanner` and `System.out` for I/O.

| Class | Responsibility |
|---|---|
| `ImageRecord` | Data model: stores id, title, description, genre, date taken, thumbnail filename |
| `ImageType` | Enum of nine genres: ASTRONOMY, ARCHITECTURE, SPORT, LANDSCAPE, PORTRAIT, NATURE, AERIAL, FOOD, OTHER |
| `ImageManager` | Manages the collection; provides add and search operations |
| `ImageAlbum` | Holds search results sorted by date; supports cursor-based navigation (`getFirst`, `getNext`, `getPrevious`) |
| `ImageFactory` | Creates `ImageRecord` instances with auto-incremented IDs; loads default sample data |
| `ThumbnailValidator` | Validates thumbnail file extensions (jpg, jpeg, png) |
| `MySorter` | Hand-written selection sort — sorts `ImageRecord` lists by date ascending |
| `MyDateSearcher` | Binary search on a sorted list to find the start index for a date range query |
| `MyDateFormater` | Manual `dd-MM-yyyy` date parser (no `DateTimeFormatter`) with leap-year support |
| `AbstractQUBApp` | Template for the application loop; all menu logic and handlers live here |
| `IOHandler` | Abstract I/O layer; all input validation and output formatting |
| `Part1IOHandler` | Concrete `IOHandler` backed by `Scanner` / `System.out` |
| `Menu`, `MenuConfig` | Menu data and rendering |
| `MessageConfig` | Centralised string constants for all prompts and error messages |
| `TableConfig` | Column widths and Unicode box-drawing strings for table output |

**Menu options:** Add Image · Search (by ID / Title / Description / Genre / Date Range) · Display All · Exit  
**Default data:** 9 sample records loaded on startup (one per `ImageType`).

### Part 2 – `QUBMediaImages`

Extends Part 1 by replacing the I/O layer with a GUI `Console` window (provided via `CSC1029Console.jar`).

| Class | Responsibility |
|---|---|
| `QUBMediaImages` | Entry point; passes `Part2IOHandler` to `AbstractQUBApp` |
| `Part2IOHandler` | Concrete `IOHandler` backed by the `Console` class; adds colour, fonts, animation, and image rendering |
| `ConsoleSetup` | Creates and configures the `Console` window (size, font, background colour) |
| `ConsoleConfig` | Named colour palette and timing/layout constants |
| `ArtConfig` | Block-character ASCII art for welcome and goodbye banners |

All application logic is inherited from `AbstractQUBApp` unchanged — only the I/O layer is swapped.

---

## Design Decisions

- **No `Collections.sort()`**: sorting is implemented manually as a selection sort in `MySorter`, using only `ArrayList.add()`, `get()`, and `size()` as permitted.
- **Binary search**: `MyDateSearcher` uses binary search on the pre-sorted list to locate the lower bound of a date range before linear scanning to the upper bound.
- **Restricted library usage**: `part01` uses only `ArrayList`, `Scanner`, and `LocalDate`. No `DateTimeFormatter`, `Comparator`, streams, or other utilities.
- **IOHandler abstraction**: `AbstractQUBApp` is entirely I/O-agnostic. Switching from a text console to a GUI console requires only a different `IOHandler` subclass — Part 2 reuses all Part 1 logic without modification.
- **Validated construction**: `ImageRecord` validates all fields in the constructor (non-null, minimum lengths, no future dates, allowed extensions). Invalid data throws `IllegalArgumentException`; the IOHandler re-prompts the user before an object is ever created.

---

## How to Run

**Dependencies:** JDK 11+, `CSC1029Console.jar` on the classpath (required for Part 2 only).

**Part 1:**
```
javac -d bin src/part01/*.java
java -cp bin part01.QUBImages
```

**Part 2:**
```
javac -cp CSC1029Console.jar -d bin src/part01/*.java src/part02/*.java
java -cp bin;CSC1029Console.jar part02.QUBMediaImages
```

---

## Author

Student submission for CSC1029 Object Oriented Programming  
School of Electronics, Electrical Engineering and Computer Science  
Queen's University Belfast
>>>>>>> master
