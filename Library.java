class Library {

    static String libraryName;
    static String location;
    static String librarianName;
    static String studentName;
    static int studentAge;
    static String bookName;
    static long contactNumber;
    static int libraryCardNumber;

    public static boolean startLibrary(String lName, String place, String librarian, String sName, int age, String book,long contact, int cardNo) {

        boolean isStarted = false;

        libraryName = lName;
        location = place;
        librarianName = librarian;
        studentName = sName;
        studentAge = age;
        bookName = book;
        contactNumber = contact;
        libraryCardNumber = cardNo;

        isStarted = true;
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