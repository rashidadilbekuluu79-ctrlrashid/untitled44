import database.Database;
import models.Book;
import models.Library;
import models.Reader;
import pecech_enum.Gender;
import pecech_enum.Genre;
import service.ServiceLibrary;
import service.impl.ServiceBookImpl;
import service.impl.ServiceLibraryImpl;
import service.impl.ServiceReaderImpl;

import java.awt.*;
import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {


        ServiceLibraryImpl sLibrary = new ServiceLibraryImpl();
        ServiceBookImpl sBook = new ServiceBookImpl();
        ServiceReaderImpl sReader = new ServiceReaderImpl();
        Scanner scanner = new Scanner(System.in);

        ArrayList<Book> books = new ArrayList<>();
        ArrayList<Reader> readers = new ArrayList<>();
        ArrayList<Library> libraries = new ArrayList<>();
        sReader.saveReader(new Reader(0L, "Rashid", "email.com", "0709898919", Gender.FEMALE));
        Database.booksDatabase.add(new Book("book", 0L, "autur", Genre.FANTASY));
        libraries.add(new Library(0L, "Библятека", "Бишкек"));

        boolean exit = true;
        while (exit) {
            System.out.println("вбери дейстиве" +
                    "\n1.Добавить Библятеку" +
                    "\n2.Вывести все Библятеку" +
                    "\n3.Вывести по id Библятеку" +
                    "\n4.Обновить по id Библятеку" +
                    "\n5.Удалить по id Библятеку" +
                    "\n6.Добавить Книгу " +
                    "\n7.Добавить читателя " +
                    "\n0.Exit - Выйти");
             try {
            int number = scanner.nextInt();
            switch (number) {
                case 1 -> {
                    System.out.println("сколко добавиш Библятеку");
                    int numberLibrary = scanner.nextInt();
                    if (numberLibrary <= 0 || numberLibrary > 7) {
                        System.out.println("нужно полажытельное число или чсло слишком бальшое");
                    }
                    for (int i = 0; i < numberLibrary; i++) {
                        System.out.println("Напишы id ");
                        int id = scanner.nextInt();
                        if (id < 0) {
                            System.out.println("нужно полажытельное число");
                        }
                        System.out.println("Напишы название Библятеки");
                        String wordName = scanner.nextLine();
                        String wordName1 = scanner.nextLine();
                        System.out.println("Напишы адрес Библятеки ");
                        String wordAddress = scanner.nextLine();
                        libraries.add(new Library(id, wordName1, wordAddress));
                    }

                    System.out.println(sLibrary.saveLibrary(libraries));
                    break;
                }
                case 2 -> {
                    System.out.println(sLibrary.getAllLibraries());
                    break;
                }
                case 3 -> {
                    System.out.println("Напишы id чтобы нати Библятеку");
                    long id = scanner.nextLong();
                    System.out.println(sLibrary.getLibraryById(id));
                }
                case 4 -> {
                    System.out.println("Нпишы id чтобы обнавить старую Библятеку ");
                    long update = scanner.nextLong();
                    System.out.println("Напишы id нового Библятеки");
                    long id = scanner.nextInt();
                    System.out.println("Напишы название нового Библятеки");
                    String wordName1 = scanner.nextLine();
                    String wordName = scanner.nextLine();
                    System.out.println("Напишы Адрес нового Библятеки");
                    String wordAddress = scanner.nextLine();
                    Library newLibrary = new Library(id, wordName, wordAddress);
                    System.out.println(sLibrary.updateLibrary(update, newLibrary));
                }
                case 5 -> {
                    System.out.println("Напишы id чтобы удалить Библятеку");
                    long delete = scanner.nextLong();
                    if (sLibrary.deleteLibrary(delete) == null) {
                        System.out.println("Не нашол по id Библятеку");
                    }
                    System.out.println(sLibrary.deleteLibrary(delete) + " удалено");
                }
                case 6 -> {
                    boolean exitBook = true;
                    while (exitBook) {
                        System.out.println("вбери дейстиве" +
                                "\n1.Добавить в Библятеку по id книгу" +
                                "\n2.Вывести все книги в Библятеки по id " +
                                "\n3.Вывести в книгу по id в Библятеке по id" +
                                "\n4.удалить книгу по id в Библятеке по id" +
                                "\n5.очистить все книги в Библятеке по id" +
                                "\n0.Exit - Выйти");
                        System.out.println();
                        int numberBook = scanner.nextInt();
                        if (numberBook < 0 || numberBook > 5) {
                            System.out.println("число должен быть плолажытельный или число слишком болшое");
                        }
                        switch (numberBook) {
                            case 1 -> {
                                System.out.println("Напишы id чтобы найти Библятеку");
                                long idLibrary = scanner.nextLong();
                                System.out.println("Напишы id книги");
                                long idBook = scanner.nextInt();
                                System.out.println("Напишы название книги");
                                String wordName1 = scanner.nextLine();
                                String wordName = scanner.nextLine();
                                System.out.println("Напишы Афтора книги");
                                String wordAuthor = scanner.nextLine();
                                System.out.println("Напишы жаныр из пред ложеного (NOVEL,STORY,DETECTIVE,FANTASY,SCIENCE,FICTION)");
                                String wordGenre = scanner.nextLine().toUpperCase();
                                Book newBook = new Book(wordName, idBook, wordAuthor, Genre.valueOf(wordGenre));
                                System.out.println(sBook.saveBook(idLibrary, newBook));
                            }
                            case 2 -> {
                                System.out.println("Напишы id чтобы найти Библятеки");
                                long idLibrary = scanner.nextLong();
                                System.out.println(sBook.getAllBooks(idLibrary));

                            }
                            case 3 -> {
                                System.out.println("Напишы id Библятеки чтобы найти книгу");
                                long idLibrary = scanner.nextLong();
                                System.out.println("Напишы id книгы ");
                                long idBook = scanner.nextLong();
                                System.out.println(sBook.getBookById(idLibrary, idBook));
                            }
                            case 4 -> {
                                System.out.println("Напишы id Библятеки чтобы удалить книгу");
                                long idLibrary1 = scanner.nextLong();
                                long idLibrary = scanner.nextLong();
                                System.out.println("Напишы id чтобы удалить книгу");
                                long idBook = scanner.nextLong();
                                sBook.deleteBook(idLibrary, idBook);
                            }
                            case 5 -> {
                                System.out.println("Напишы id Библятеки чтобы очистить все книги");
                                long idLibrary = scanner.nextLong();
                                sBook.clearBooksByLibraryId(idLibrary);
                            }
                            case 0 -> exitBook = false;
                        }

                    }
                }
                case 7 -> {

                    boolean exitReader = true;
                    while (exitReader) {
                        System.out.println("Выберите дейстиве" +
                                "\n1.Добавить читателья " +
                                "\n2.Получить все читательил " +
                                "\n3.Получить читателбя по id" +
                                "\n4.Обнавить читателья по id" +
                                "\n5.Добавить читателья в Бибдятеку по id" +
                                "\n0.Выход ");
                        int numberReader = scanner.nextInt();
                        switch (numberReader) {

                            case 1 -> {
                                System.out.println("Наишыте id читателья");
                                long idReader = scanner.nextLong();
                                System.out.println("Напишы полное имя Читателья");
                                String wordFullName1 = scanner.nextLine();
                                String wordFullName = scanner.nextLine();
                                System.out.println("Напишы email читателья");
                                String wordEmail = scanner.nextLine();
                                System.out.println("Напишы номер телефона чмтателья");
                                String wordPhoneNumber = scanner.nextLine();
                                System.out.println("Напишы пол читателя на англиском (FEMALE,MALE)");
                                String wordGender = scanner.nextLine().toUpperCase();
                                Reader reader = new Reader(idReader, wordFullName, wordEmail, wordPhoneNumber, Gender.valueOf(wordGender));
                                sReader.saveReader(reader);
                                System.out.println("успешно Добавлено");
                            }
                            case 2 -> System.out.println(sReader.getAllReaders());
                            case 3 -> {
                                System.out.println("Напишы id чилателья чтобы найти");
                                long idReader = scanner.nextLong();
                                System.out.println(sReader.getReaderById(idReader));
                            }
                            case 4 -> {
                                System.out.println("Наишыте id читателья чтобы обновить");
                                long idReader = scanner.nextLong();
                                System.out.println("Напишыте нового id читателья");
                                long newIdReader = scanner.nextLong();
                                System.out.println("Напишы полное имя Читателья");
                                String wordFullName1 = scanner.nextLine();
                                String wordFullName = scanner.nextLine();
                                System.out.println("Напишы email читателья");
                                String wordEmail = scanner.nextLine();
                                System.out.println("Напишы номер телефона чмтателья");
                                String wordPhoneNumber = scanner.nextLine();
                                System.out.println("Напишы пол читателя на англиском (FEMALE,MALE)");
                                String wordGender = scanner.nextLine().toUpperCase();
                                Reader reader = new Reader(idReader, wordFullName, wordEmail, wordPhoneNumber, Gender.valueOf(wordGender));
                                System.out.println(sReader.updateReader(idReader, reader) + "Обновлен читатель");
                            }
                            case 5 -> {
                                System.out.println("Напишыте id Библятеки чтобы добавить читателя");
                                long idLibrary = scanner.nextLong();
                                System.out.println("Напишыте id читателья чтобы добавить в Бибдятеку");
                                long idReader = scanner.nextLong();
                                sReader.assignReaderToLibrary(idReader, idLibrary);
                            }
                            case 0 -> exitReader = false;
                        }
                    }
                }
                case 0->exit=false;
            }

             } catch (InputMismatchException e) {
                 System.out.println("Ошибка вода Введите число!");
                 scanner.nextLine();
             }catch (NullPointerException e){
                 System.out.println("Ошыпка не найден ");
             }catch (IllegalArgumentException e) {
                 System.out.println("Ошибка " + e.getMessage());
             } catch (Exception e) {
                 System.out.println("Неизвестная ошибка: " + e.getMessage());
             }
        }

    }

}
