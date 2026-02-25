public class Problem_3_test {

        public static void main(String[] args) {

            Professor Sirojiddin = new Professor("Sirojiddin");
            Professor Someone = new Professor("Someone");

            Book book1 = new Book("Anor", "Shaftoli");
            Book book2 = new Book("OOP", "Prof");


            System.out.println("Professors: " + Sirojiddin + " and " + Someone);
            System.out.println("Books: " + book1 + ", " + book2 );

            LibrarySystem library = new LibrarySystem();

            library.checkout(Sirojiddin, book1);
            library.checkout(Someone, book2);
            library.checkoutWithDetails(Someone, book1);

            System.out.println("Professor still exists: " + Sirojiddin);
            System.out.println("Book still exists: " + book1);


            library.checkout(Sirojiddin, book1);
            library.checkout(Sirojiddin, book2);



            System.out.println("Same Book, Different Professors: ");
            library.checkout(Sirojiddin, book1);
            library.checkout(Someone, book1);
            
        }

}
