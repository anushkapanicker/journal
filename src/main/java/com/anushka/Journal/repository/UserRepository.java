package com.anushka.Journal.repository;

import com.anushka.Journal.entity.JournalEntry;
import com.anushka.Journal.entity.Users;
import org.apache.catalina.User;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface UserRepository extends MongoRepository<Users, ObjectId> {

    Users findByUsername(String username);

    void deleteByUsername(String username);
}
