package Exam2;

import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {

        Library library = new Library();

        Book pipi = new Book("pipi", "Astrid Lindgren");
        Book underkastelse = new Book("Underkastelse", "Michael");
        Book imGladMyMomDied = new Book("Im glad my mom died", "Christel");
        Book sociologienIDetDanskeSamfund = new Book("Sociologien i det danske samfund", "Carsten");


        library.addBook(pipi);
        library.addBook(underkastelse);
        library.addBook(imGladMyMomDied);
        library.addBook(sociologienIDetDanskeSamfund);

        library.borrowBook("piPi");
        library.borrowBook("pipi");


        library.returnBook("pipi");

        ArrayList<Book> loanableBooks = library.getAvailableBooks();
        for(Book book : loanableBooks) {
            System.out.println(book.getTitle());
        }



    }
}
