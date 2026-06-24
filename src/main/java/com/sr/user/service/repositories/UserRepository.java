package com.sr.user.service.repositories;

import com.sr.user.service.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;


public interface UserRepository extends JpaRepository<User,String> {

    // implement any custom method  or query then write here
}
