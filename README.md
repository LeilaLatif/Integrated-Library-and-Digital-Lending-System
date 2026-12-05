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
        this shows runtime polymorphism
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