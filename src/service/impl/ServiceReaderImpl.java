package service.impl;

import database.Database;
import models.Library;
import models.Reader;
import service.ServiceReader;

import java.util.List;

public class ServiceReaderImpl implements ServiceReader {
    @Override
    public void saveReader(Reader reader) {
        Database.readersDatabase.add(reader);
    }

    @Override
    public List<Reader> getAllReaders() {
        return Database.readersDatabase;
    }

    @Override
    public Reader getReaderById(Long id) {
        for (Reader reader : Database.readersDatabase){
            if (reader.getId()==id){
                return reader;
            }
        }
        return null;
    }

    @Override
    public Reader updateReader(Long id, Reader reader) {
        for (int i = 0; i < Database.readersDatabase.size(); i++) {
            if (Database.readersDatabase.get(i).getId()==id){
                Database.readersDatabase.set(i,reader);
                break;
            }
        }
        return null;
    }

    @Override
    public void assignReaderToLibrary(Long readerId, Long libraryId) {
     Library library = new ServiceLibraryImpl().getLibraryById(libraryId);
     if (library!=null){
        for (Reader reader : Database.readersDatabase){
            if (reader.getId()==readerId){
                library.getReaders().add(reader);
            }
        }
     }
        System.out.println("не найден Библятека по этой id");
    }
}
