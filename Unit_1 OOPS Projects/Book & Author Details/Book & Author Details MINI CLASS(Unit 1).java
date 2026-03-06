import java.util.Scanner;
class Author {
 String name;
 String email;
void setAuthorDetails(String name, String email) {
 this.name = name;
 this.email = email;
 }
void displayAuthor() {
 System.out.println("Author Name: " + name);
 System.out.println("Author Email: " + email);
 }
}
class Book {
 String title;
 double price;
void setBookDetails(String title, double price) {
 this.title = title;
 this.price = price;
 }
 void displayBook() {
 System.out.println("Book Title: " + title);
 System.out.println("Book Price: " + price);
 }
}