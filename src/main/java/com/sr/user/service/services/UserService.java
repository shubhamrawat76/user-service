package com.sr.user.service.services;


import com.sr.user.service.entities.User;
import org.springframework.stereotype.Service;
import  java.util.List;
import java.util.Optional;

@Service
public interface UserService {


    User saveUser(User user);


    List<User> getAllUser();

    User getUser(String userId);

    User deleteUser(String userId);

    User updateUser(String userId,User user);


}
