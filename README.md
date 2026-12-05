// Part one was to create the models which will be the objects in the program.
    We created:
        LibraryItem
            Book (extends Libraryitem)
            Ebook (extends LibraryItem)
        Member
            StudentMember (extends Member)
            StaffMember (extends Member)
        Loan: uses association and stores objects within its objects
                stores libraryItem(book/ebook) and member(student/staff) objects
                item due date, borrow date, isOverdue() and calculateDaysLate()
                also setduedate (if renewal) and boolean setreturned (if returned)
                in constructor duedate is borrowdate + member.getLoanDuration() as it differs students - staff
            object collaboration by creating an object from another class and using its methods in the class
                this.dueDate = (borrowDate.plusDays(member.getLoanDuration())); //object collaboration

        Reservation:
                stores info about a reservation, used for a reservation queu as
                there is reservationDate

    1. The classes will store the exceptions of their objects and throw
        and the caller of an object from that class catches it with try and catch.

    2. loan uses association, there is objects as variables inside an object. this must be shown
    in the UML diagram

    3. loans and libraryitem use similar methods. loan uses calculateLateFee that calculates the days the
    loan has been overdue and calculateFine from libraryiteam otoh calculates the fee per those days overdue

    4. a method that is not void will end when it finds a return statement, just like a try... will end when
    it finds throw new exception even if there is another block of code below
    \\A method that returns something ends when it reaches a return, and a method ends when it reaches
    a throw, except that throw passes control to a matching catch block if one exists.

//Part 2 is to do the library manager and all its operations
LibraryManager:
    the constructor initializes the arraylists for the main models to do the operations
    the various methods are operations to borrow items(book or ebook), return items, renew items etc.
    Seed Data:
        //this shows runtime polymorphism
        LibraryItems (arraylist items)
            Book
            EBook
        Members (arrayList members)
            StudentMember
            StaffMember
        Loans (arrayList loans)
            loans has 2 constructors. one used by the operations
            and another with an extra argument to set the duedate manually.
            the second constructor is used here to add:
            --> Overdue loans for 2 members

//Part 3 is adding testing test to make sure that everything created until now works well

```java


        (part below is ai generated)
// Part 4 is to create the GUI with Swing to allow the user to interact
// with the library manager and its operations without using the console on the terminal.

    We created:

        LibraryApp
            The main entry point of the program.
            It creates the LibraryManager, initializes the seed data
            creates the main GUI window and makes it visible.
            SwingUtilities.invokeLater is used to start the GUI safely on the Event Dispatch Thread.

        LibraryMainFrame
            // The main window of the application.
            // It connects all the different panels and controls navigation
            // between them using CardLayout.
            // It also receives the LibraryManager object and passes it
            // to the panels that need to perform library operations.

        NavigationPanel
            // Contains the buttons used to navigate between the screens.
            // When a button is clicked, it sends the selected screen name
            // to the LibraryMainFrame using a Consumer and a method reference.

        HeaderPanel
            // Displays the current screen title and the inventory scan button.
            // The button calls the method that starts the background scan.

        StatusPanel
            // Displays the current status message and a progress bar.
            // It is updated while the inventory scan is running.

        DashboardPanel
            // Shows the total number of library items, members, active loans
            // and overdue loans.
            // It also displays the active loans in a table.

            // It uses SwingWorker to perform the inventory scan in the background.
            // The available copies are first copied into a snapshot so that
            // the background task does not access the live library objects.
            // The progress is published and displayed in the progress bar,
            // keeping the GUI responsive while the operation is running.

        CatalogPanel
            // Displays the books and ebooks stored in the LibraryManager.
            // It uses a JTable to show the item ID, format, title, author
            // and available copies.
            // The user can search for items by title using a JTextField
            // and a button that calls searchItems() from LibraryManager.

        MembersPanel
            // Displays the members and their information in a table.
            // It also allows the user to enter a member ID and view
            // that member's borrowing history.

        CirculationPanel
            // Contains the forms to borrow, return and renew library items.
            // The user enters the member ID, item ID or loan ID.
            // The buttons call the corresponding operations from LibraryManager.
            // After an operation, the panels are refreshed so that the
            // updated information is displayed.

        ReservationsPanel
            // Allows the user to place a reservation by entering
            // a member ID and an item ID.
            // It also displays the reservations stored in LibraryManager.

        GuiSupport
            // Contains reusable methods used by the different GUI panels.
            // It creates tables, checks that text fields are not empty,
            // adds loan information to tables and displays success or error
            // messages using JOptionPane.

    // The GUI does not contain the main library rules or operations.
    // Instead, it calls the methods from LibraryManager, which performs
    // the actual operations using the model objects created in Part 1.

    // This demonstrates the separation between the model, service and GUI
    // packages, as each package has its own responsibility.

    // The GUI also demonstrates event handling through ActionListener,
    // where an operation is executed when the user clicks a button.

    // The different screens are connected through LibraryMainFrame,
    // allowing the user to navigate between them and see the updated data.

    // Input validation and try-catch are used to handle invalid inputs
    // or operations, displaying clear error messages to the user.

    // The background inventory scan demonstrates multithreading.
    // SwingWorker performs the operation outside the GUI event thread,
    // while process() and done() update the GUI safely on the Swing
    // Event Dispatch Thread.
```