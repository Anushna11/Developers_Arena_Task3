# Project Documentation: Library Management System

## System Architecture
The application follows a standard monolithic architectural pattern suitable for console applications.
- **Models (`Book`, `Member`):** Represent the core entities.
- **Service (`Library`):** Acts as the business logic layer, coordinating interactions between models and handling data persistence.
- **UI (`LibrarySystem`):** Provides the interactive command-line interface, parsing user input and delegating commands to the `Library` service.

## Class Diagram Description
1. **Book:**
   - **Fields:** `isbn`, `title`, `author`, `genre`, `isAvailable`, `dueDate`.
   - **Methods:** Getters/Setters, `toString()`, `toFileString()`.
2. **Member:**
   - **Fields:** `memberId`, `name`, `contactNumber`, `borrowedBooks`, `totalFines`.
   - **Methods:** Getters/Setters, `addBorrowedBook()`, `removeBorrowedBook()`, `addFine()`, `payFines()`, `toString()`, `toFileString()`.
3. **Library:**
   - **Fields:** `books` (List), `members` (List).
   - **Methods:** `addBook()`, `removeBook()`, `registerMember()`, `borrowBook()`, `returnBook()`, `saveData()`, `loadData()`.
4. **LibrarySystem:**
   - **Methods:** `main()`, `printMenu()`, `addBookFlow()`, `registerMemberFlow()`.

## Encapsulation Explanation
Encapsulation is the bundling of data and the methods that operate on that data. In this system:
- The `Book`'s `isAvailable` status cannot be arbitrarily changed by external classes without calling `setAvailable()`.
- The `Member`'s `borrowedBooks` list is private. Other classes must use `addBorrowedBook()` or `removeBorrowedBook()`, preventing unauthorized modification of the collection structure.

## Data Structures Used
- **`ArrayList<Book>` & `ArrayList<Member>`:** Used in the `Library` class because they offer $O(1)$ indexed access and dynamic resizing. Since the primary operations are iterating over the lists (e.g., displaying, saving) or adding to the end, `ArrayList` is optimal.
- **`List<Book>`:** Used within `Member` to track borrowed books.
- **Text Files (CSV format):** Used for persistent storage, offering a simple serialization mechanism suitable for beginners.

## Borrow/Return Workflow
### Borrow Workflow
1. User provides `memberId` and `isbn`.
2. System validates member existence.
3. System validates book existence and availability.
4. Book `isAvailable` flag is set to `false`.
5. Book `dueDate` is set to `current_date + 14 days`.
6. Book is added to Member's `borrowedBooks` list.

### Return Workflow
1. User provides `memberId` and `isbn`.
2. System validates member and book.
3. System confirms Member actually possesses the book.
4. System checks if `current_date > dueDate`. If true, calculates `days_late * $1.00` and adds to Member's `totalFines`.
5. Book `isAvailable` flag is set to `true`, `dueDate` is set to `null`.
6. Book is removed from Member's `borrowedBooks` list.

## Testing Cases
1. **Valid Borrow:** Borrow an available book. (Expected: Success, status updates).
2. **Invalid Borrow:** Borrow a book already marked as unavailable. (Expected: Error message).
3. **Invalid Return:** Return a book the member did not borrow. (Expected: Error message).
4. **Late Return:** Simulate a return past the 14-day mark. (Expected: Fine accurately calculated and added to member profile).
5. **Input Validation:** Enter letters when a numeric menu choice is expected. (Expected: Caught by `InputMismatchException`, prompts again).
