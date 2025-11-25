package service.impl;

import database.Database;
import models.Library;
import service.ServiceLibrary;

import java.util.List;

public class ServiceLibraryImpl implements ServiceLibrary {
    @Override
    public List<Library> saveLibrary(List<Library> libraries) {
        Database.libraryDatabase.addAll(libraries);
        return libraries;
    }

    @Override
    public List<Library> getAllLibraries() {
        return Database.libraryDatabase;
    }

    @Override
    public Library getLibraryById(Long id) {
        for (Library library: Database.libraryDatabase){
            if (library.getId()==id){
                return library;
            }
        }
        return null;
    }

    @Override
    public Library updateLibrary(Long id, Library newLibrary) {
        for (Library library : Database.libraryDatabase) {
            if (library.getId()==id){
                library.setId(newLibrary.getId());
                library.setName(newLibrary.getName());
                library.setAddress(newLibrary.getAddress());
                Database.libraryDatabase.add(newLibrary);
                return newLibrary;
            }
        }
        return null;
    }

    @Override
    public String deleteLibrary(Long id) {
        for (Library library: Database.libraryDatabase){
            if (library.getId()==id){
                Database.libraryDatabase.remove(library);
                return "Удалено успешно";
            }
        }
        return "Ошыпка не найден id ";
    }

}
