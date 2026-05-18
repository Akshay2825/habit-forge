package com.hf.service;


import com.hf.model.User;

import java.util.Optional;

public interface UserService {

    User createUser(User user);

    Optional<User> getUserById(String id);
}
