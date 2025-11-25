package service.impl;

import database.Database;
import models.Book;
import models.Library;
import service.ServiceBook;

import java.util.List;

public class ServiceBookImpl implements ServiceBook {
    public List<Book> saveBook(Long libraryId, Book book) {
        Library library = new ServiceLibraryImpl().getLibraryById(libraryId);
        if (library!=null){
            library.getBooks().add(book);
            Database.booksDatabase.add(book);
            System.out.println("успешно добавлено");
            return library.getBooks();
        }
        return null;
    }

    @Override
    public List<Book> getAllBooks(Long libraryId) {
        Library library = new ServiceLibraryImpl().getLibraryById(libraryId);
        if (library!=null){
            new ServiceLibraryImpl().getLibraryById(libraryId);
            return Database.booksDatabase;
        }
            return null;
    }

    @Override
    public Book getBookById(Long libraryId, Long bookId) {
        for (Book book : Database.booksDatabase){
            if (book.getId()==libraryId){
                return book;
            }
        }
        return null;
    }

    @Override
    public String deleteBook(Long libraryId, Long bookId) {
        for (Book book : Database.booksDatabase){
            if (book.getId()==libraryId){
                Database.booksDatabase.remove(book);
                System.out.println("успешно удалено");
                break;
            }
        }
        return "Ошыпка не нашол id";
    }

    @Override
    public void clearBooksByLibraryId(Long libraryId) {
        for (Library library : Database.libraryDatabase){
            if (library.getId()==libraryId){
                Database.booksDatabase.clear();
                System.out.println("успешно очишено");
                break;
            }
        }

    }
}
