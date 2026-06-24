package com.sr.user.service.controller;


import com.sr.user.service.entities.User;
import com.sr.user.service.repositories.UserRepository;
import com.sr.user.service.services.UserService;
import org.apache.coyote.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("users")
public class UserController {

    @Autowired
    private UserService userService;
    @Autowired
    private UserRepository userRepository;



    @PostMapping
    public ResponseEntity<User> createUser(@RequestBody User user){
        User  user1 =userService.saveUser(user);
        return ResponseEntity.status(HttpStatus.CREATED).body(user1);
    }



    @GetMapping("{userId}")
    public ResponseEntity<User> getSingleUser(@PathVariable String userId){
       User user= userService.getUser(userId);
        return ResponseEntity.ok(user);
    }


    //get all users

    @GetMapping
    public ResponseEntity<List<User>> getAllUsers(){
        List<User> allUser = userService.getAllUser();

        return ResponseEntity.ok(allUser);
    }

    //delete the user
    @DeleteMapping("{userId}")
    public ResponseEntity<User> deleteUser(@PathVariable String userId) {
        User user = userService.deleteUser(userId);
        return ResponseEntity.ok(user);
    }

    @PutMapping("{userId}")
    public ResponseEntity<User> updateUser(@PathVariable String userId, @RequestBody User user) {
        User updatedUser = userService.updateUser(userId, user);
        return ResponseEntity.ok(updatedUser);
    }
}
