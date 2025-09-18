package com.nie.Repositories;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.nie.Models.User;

public interface UserRepository extends MongoRepository<User, String> {
    

}