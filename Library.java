class Library {

    static String libraryName;
    static String location;
    static String librarianName;
    static String studentName;
    static int studentAge;
    static String bookName;
    static long contactNumber;
    static int libraryCardNumber;

    public static boolean startLibrary(String lName, String place, String librarian,String sName, int age, String book,long contact, int cardNo) {

        boolean isStarted = false;

        boolean isLibraryNameValid = false;
        boolean isLocationValid = false;
        boolean isLibrarianNameValid = false;
        boolean isStudentNameValid = false;
        boolean isStudentAgeValid = false;
        boolean isBookNameValid = false;
        boolean isContactNumberValid = false;
        boolean isLibraryCardNumberValid = false;

        if (lName != null) {
            libraryName = lName;
            isLibraryNameValid = true;
        } else
            System.out.println("Invalid Library Name");

        if (place != null) {
            location = place;
            isLocationValid = true;
        } else
            System.out.println("Invalid Location");

        if (librarian != null) {
            librarianName = librarian;
            isLibrarianNameValid = true;
        } else
            System.out.println("Invalid Librarian Name");

        if (sName != null) {
            studentName = sName;
            isStudentNameValid = true;
        } else
            System.out.println("Invalid Student Name");

        if (age > 0) {
            studentAge = age;
            isStudentAgeValid = true;
        } else
            System.out.println("Invalid Student Age");

        if (book != null) {
            bookName = book;
            isBookNameValid = true;
        } else
            System.out.println("Invalid Book Name");

        if (contact != 0L) {
            contactNumber = contact;
            isContactNumberValid = true;
        } else
            System.out.println("Invalid Contact Number");

        if (cardNo > 0) {
            libraryCardNumber = cardNo;
            isLibraryCardNumberValid = true;
        } else
            System.out.println("Invalid Library Card Number");

        if (isLibraryNameValid == true &&
            isLocationValid == true &&
            isLibrarianNameValid == true &&
            isStudentNameValid == true &&
            isStudentAgeValid == true &&
            isBookNameValid == true &&
            isContactNumberValid == true &&
            isLibraryCardNumberValid == true) {

            isStarted = true;
        }

        return isStarted;
    }

    public static void getLibrary() {

        System.out.println("Library Name : " + libraryName);
        System.out.println("Location : " + location);
        System.out.println("Librarian Name : " + librarianName);
        System.out.println("Student Name : " + studentName);
        System.out.println("Student Age : " + studentAge);
        System.out.println("Book Name : " + bookName);
        System.out.println("Contact Number : " + contactNumber);
        System.out.println("Library Card Number : " + libraryCardNumber);
    }
}