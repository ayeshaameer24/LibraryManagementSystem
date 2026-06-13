package service;

import model.Book;
import exception.BookNotFoundException;

import java.util.ArrayList;

public class LibraryService {

    private ArrayList<Book> books = new ArrayList<>();

    public void addBook(Book book) {
        books.add(book);
    }

    public void deleteBook(int id) throws BookNotFoundException {

            Book book = searchBook(id);

            books.remove(book);
        }

    public Book searchBook(int id) throws BookNotFoundException {

        for(Book b : books){

            if(b.getId()==id){
                return b;
            }
        }

        throw new BookNotFoundException("Book Not Found");
    }

    public ArrayList<Book> getBooks() {
        return books;
    }

    public void issueBook(int id) throws BookNotFoundException {

        Book book = searchBook(id);

        book.setIssued(true);
    }

    public void returnBook(int id) throws BookNotFoundException {

        Book book = searchBook(id);

        book.setIssued(false);
    }
}