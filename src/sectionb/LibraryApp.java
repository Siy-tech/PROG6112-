package sectionb;

import java.util.Scanner;

public class LibraryApp {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Library library = new Library(5);

        int choice;
        do {
            System.out.println("\nLIBRARY MENU ");
            System.out.println("------------------------------------");
            System.out.println("1. Add Book");
            System.out.println("2. Borrow Book");
            System.out.println("3. Return Book");
            System.out.println("4. Print Report");
            System.out.println("0. Exit");
            System.out.print("Enter choice: ");
            choice = input.nextInt();
            input.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter book title: ");
                    String title = input.nextLine();
                    System.out.print("Enter author: ");
                    String author = input.nextLine();
                    if (library.addBook(title, author)) {
                        System.out.println("Book added successfully!");
                    } else {
                        System.out.println("Library is full!");
                    }
                    break;
                case 2:
                    System.out.print("Enter book title to borrow: ");
                    String borrowTitle = input.nextLine();
                    if (library.borrowBook(borrowTitle)) {
                        System.out.println("Book borrowed successfully!");
                    } else {
                        System.out.println("Book not found or already borrowed!");
                    }
                    break;
                case 3:
                    System.out.print("Enter book title to return: ");
                    String returnTitle = input.nextLine();
                    if (library.returnBook(returnTitle)) {
                        System.out.println("Book returned successfully!");
                    } else {
                        System.out.println("Book not found!");
                    }
                    break;
                case 4:
                    System.out.println(library.printReport());
                    break;
                case 0:
                    System.out.println("Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice, try again.");
            }
        } while (choice != 0);

        input.close();
    }
}

/* References

The Independent Institute of Education (IIE) (2025) PROG6112: Lecture Resources and Learning Materials. The IIE, South Africa.
OpenAI (2025) ChatGPT (AI language model). Available at: https://chat.openai.com/ (Accessed: 6 September 2025).

*/

