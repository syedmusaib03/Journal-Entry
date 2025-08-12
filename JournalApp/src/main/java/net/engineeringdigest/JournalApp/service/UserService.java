package net.engineeringdigest.JournalApp.service;

import net.engineeringdigest.JournalApp.entity.User;
import net.engineeringdigest.JournalApp.repository.UserEntryRepository;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.objenesis.instantiator.basic.ObjectStreamClassInstantiator;

import java.util.List;
import java.util.Objects;
import java.util.Optional;

public class UserService {
    @Autowired
    private UserEntryRepository userEntryRepository;

    public void saveEntry(User user) {
        userEntryRepository.save(user);

    }

    public List<User> getAll(){
        return userEntryRepository.findAll();
    }

    public Optional<User>  findById(ObjectId id){
        return userEntryRepository.findById(id);
    }

    public void deleteById(ObjectId id){
        userEntryRepository.deleteById(id);
    }


}
