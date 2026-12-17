package Exam2;

import java.util.ArrayList;

public class Library {
    private ArrayList<Book> books;


    public void addBook(Book book) {
        books.add(book);
    }
    public Library() {
        books = new ArrayList<>();
    }


    public boolean borrowBook(String title) {
        Book book = findBookOnTitle(title);
            if(book != null) {
                if(book.getIsBorrowed()) {
                    System.out.println("Sadly " + title + " is already loaned out");
                    return false;
                }
                book.setIsBorrowed(true);
                System.out.println("You have loaned, " + book.getTitle());
                return true;
            }
        System.out.println("We dont own such a book with the title "+ title);
        return false;
    }

    public void returnBook(String title) {
        Book returnedBook = findBookOnTitle(title);
        if(returnedBook != null) {
            System.out.println("Thank you for returning " + title);
            returnedBook.setIsBorrowed(false);
            return;
        }
        System.out.println("We dont have such a book with the title: " + title);
    }

    private Book findBookOnTitle(String title) {
        for(Book book : books) {
            if(book.getTitle().equalsIgnoreCase(title)){
               return book;
            }
        }
        return null;
    }

    public ArrayList<Book> getAvailableBooks() {
        ArrayList<Book> availableBook = new ArrayList<>();
        for (Book book : books) {
            if(!book.getIsBorrowed()) {
                availableBook.add(book);
            }
        }
        return availableBook;
    }
}
