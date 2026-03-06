public class Main {
 public static void main(String[] args) {
 Scanner s = new Scanner(System.in);
 Author author = new Author();
 Book book = new Book();
 System.out.println("Enter Author Name:");
 String authorName = s.nextLine();
 System.out.println("Enter Author Email:");
 String authorEmail = s.nextLine();
 author.setAuthorDetails(authorName, authorEmail);
 System.out.println("Enter Book Title:");
 String bookTitle = s.nextLine();
 System.out.println("Enter Book Price:");
 double price = s.nextDouble();
 book.setBookDetails(bookTitle, price);
 author.displayAuthor();
 book.displayBook();
 }
}
