package com.in;

import java.util.*;

public class LibrarySystem {

    /* ================= BOOK CLASS ================= */
    static class Book {
        private int id;
        private String name;
        private String author;
        private boolean issued;

        public Book(int id, String name, String author) {
            this.id = id;
            this.name = name;
            this.author = author;
            this.issued = false;
        }

        public int getId() { return id; }
        public String getName() { return name; }
        public String getAuthor() { return author; }
        public boolean isIssued() { return issued; }
        public void setIssued(boolean issued) { this.issued = issued; }
    }

    /* ================= USER CLASS ================= */
    static class User {
        private int userId;
        private String userName;

        public User(int userId, String userName) {
            this.userId = userId;
            this.userName = userName;
        }

        public int getUserId() { return userId; }
        public String getUserName() { return userName; }
    }

    /* ================= INTERFACE ================= */
    interface LibraryOperations {
        void addBook(Book book);
        void viewBooks();
        void viewUsers();
        void issueBook(int bookId, int userId) throws Exception;
        void returnBook(int bookId) throws Exception;
    }

    /* ================= IMPLEMENTATION ================= */
    static class LibraryImpl implements LibraryOperations {

        List<Book> books = new ArrayList<>();
        List<User> users = new ArrayList<>();

        public LibraryImpl() {

            // Default Books
            books.add(new Book(1,"Java Programming","James Gosling"));
            books.add(new Book(2,"Python Basics","Guido"));
            books.add(new Book(3,"C++ Fundamentals","Bjarne"));

            // Default Users
            users.add(new User(101,"Raju"));
            users.add(new User(102,"Sneha"));
            users.add(new User(103,"Arjun"));
        }

        public void addBook(Book book) {
            books.add(book);
            System.out.println("Book added successfully.");
        }

        public void viewBooks() {
            for(Book b : books) {
                System.out.println("ID:"+b.getId()+" | Name:"+b.getName()+" | Author:"+b.getAuthor()+" | Issued:"+b.isIssued());
            }
        }

        public void viewUsers() {
            for(User u : users) {
                System.out.println("ID:"+u.getUserId()+" | Name:"+u.getUserName());
            }
        }

        public void issueBook(int bookId, int userId) throws Exception {

            Book foundBook = null;
            User foundUser = null;

            for(Book b : books)
                if(b.getId() == bookId)
                    foundBook = b;

            for(User u : users)
                if(u.getUserId() == userId)
                    foundUser = u;

            if(foundBook == null)
                throw new Exception("Book not found.");

            if(foundUser == null)
                throw new Exception("User not found.");

            if(foundBook.isIssued())
                throw new Exception("Book already issued.");

            foundBook.setIssued(true);

            System.out.println("Book issued successfully to " + foundUser.getUserName());
        }

        public void returnBook(int bookId) throws Exception {

            for(Book b : books) {
                if(b.getId() == bookId) {

                    if(!b.isIssued())
                        throw new Exception("Book was not issued.");

                    b.setIssued(false);
                    System.out.println("Book returned successfully.");
                    return;
                }
            }

            throw new Exception("Book not found.");
        }
    }
    
    /* ================= MAIN METHOD ================= */
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        LibraryImpl lib = new LibraryImpl();

        while(true) {

            System.out.println("\n===== LIBRARY MENU =====");
            System.out.println("1.Add Book");
            System.out.println("2.View Books");
            System.out.println("3.View Users");
            System.out.println("4.Issue Book");
            System.out.println("5.Return Book");
            System.out.println("6.Exit");

            System.out.print("Enter choice: ");

            if(!sc.hasNextInt()){
                System.out.println("Invalid input. Enter numbers only.");
                sc.next();
                continue;
            }

            int choice = sc.nextInt();

            try {

                switch(choice) {

                    case 1:
                        System.out.print("Enter Book ID: ");
                        int id = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Enter Book Name: ");
                        String name = sc.nextLine();

                        System.out.print("Enter Author: ");
                        String author = sc.nextLine();

                        lib.addBook(new Book(id,name,author));
                        break;

                    case 2:
                        lib.viewBooks();
                        break;

                    case 3:
                        lib.viewUsers();
                        break;

                    case 4:
                        System.out.print("Enter Book ID: ");
                        int bid = sc.nextInt();

                        System.out.print("Enter User ID: ");
                        int uid = sc.nextInt();

                        lib.issueBook(bid,uid);
                        break;

                    case 5:
                        System.out.print("Enter Book ID: ");
                        lib.returnBook(sc.nextInt());
                        break;

                    case 6:
                        System.out.println("Thank you for using Library System.");
                        sc.close();
                        System.exit(0);

                    default:
                        System.out.println("Invalid choice.");
                }
            }
            catch(Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }
}
