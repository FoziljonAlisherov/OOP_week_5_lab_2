public class LibrarySystem {

    public void checkout(Professor p, Book b) {
        // Professor and Book interact through this method
        System.out.println(p.getName() + " has checked out " + b.getTitle() + " for research.");
    }

    // Optional: Overloaded method for more detailed output
    public void checkoutWithDetails(Professor p, Book b) {
        System.out.println("📚 LIBRARY CHECKOUT 📚");
        System.out.println("Professor: " + p.getName());
        System.out.println("Book: " + b.toString());
        System.out.println("Purpose: Academic Research");
        System.out.println("Due Date: 2 weeks from checkout\n");
    }
}