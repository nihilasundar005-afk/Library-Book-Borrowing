import java.util.*; 
class Book { 
String title; 
boolean isBorrowed; 
int borrowDays; 
Book(String title) { 
this.title = title; 
this.isBorrowed = false; 
this.borrowDays = 0; 
} 
} 
public class LibrarySystem { 
static Scanner sc = new Scanner(System.in); 
static List<Book> books = new ArrayList<>(); 
public static void main(String[] args) { 
books.add(new Book("Java Programming")); 
books.add(new Book("Data Structures")); 
books.add(new Book("Operating Systems")); 
int choice; 
do { 
System.out.println("\n===== Library System ====="); 
System.out.println("1. Display Book List"); 
System.out.println("2. Borrow Book"); 
System.out.println("3. Return Book"); 
System.out.println("4. Display Details"); 
System.out.println("5. Exit"); 
System.out.print("Enter choice: "); 
choice = sc.nextInt(); 
switch (choice) { 
case 1: 
displayBooks(); 
break; 
case 2: 
borrowBook(); 
break; 
case 3: 
returnBook(); 
break; 
case 4: 
displayDetails(); 
break; 
case 5: 
System.out.println("Exiting..."); 
break; 
default: 
System.out.println("Invalid choice!"); 
} 
} while (choice != 5); 
} 
static void displayBooks() { 
System.out.println("\nAvailable Books:"); 
for (int i = 0; i < books.size(); i++) { 
System.out.println((i + 1) + ". " + books.get(i).title + 
(books.get(i).isBorrowed ? " (Borrowed)" : " (Available)")); 
} 
} 
static void borrowBook() { 
displayBooks(); 
System.out.print("Select book number: "); 
int index = sc.nextInt() - 1; 
if (index >= 0 && index < books.size()) { 
Book book = books.get(index); 
if (!book.isBorrowed) { 
System.out.print("Enter number of days to borrow: "); 
int days = sc.nextInt(); 
book.isBorrowed = true; 
book.borrowDays = days; 
System.out.println("Book borrowed successfully!"); 
} else { 
System.out.println("Book already borrowed!"); 
} 
} else { 
System.out.println("Invalid selection!"); 
} 
} 
static void returnBook() { 
displayBooks(); 
System.out.print("Select book number to return: "); 
int index = sc.nextInt() - 1; 
if (index >= 0 && index < books.size()) { 
Book book = books.get(index); 
if (book.isBorrowed) { 
System.out.print("Enter actual days used: "); 
int actualDays = sc.nextInt(); 
int fine = calculateFine(book.borrowDays, actualDays); 
book.isBorrowed = false; 
book.borrowDays = 0; 
System.out.println("Book returned successfully!"); 
System.out.println("Fine: ₹" + fine); 
} else { 
System.out.println("This book was not borrowed!"); 
} 
} else { 
System.out.println("Invalid selection!"); 
} 
} 
static int calculateFine(int allowedDays, int actualDays) { 
int finePerDay = 5; 
if (actualDays > allowedDays) { 
int delay = actualDays - allowedDays; 
return delay * finePerDay; 
} 
return 0; 
} 
static void displayDetails() { 
System.out.println("\nBook Details:"); 
for (Book book : books) { 
System.out.println("Title: " + book.title); 
System.out.println("Status: " + (book.isBorrowed ? "Borrowed" : "Available")); 
System.out.println("---------------------"); 
} 
} 
}