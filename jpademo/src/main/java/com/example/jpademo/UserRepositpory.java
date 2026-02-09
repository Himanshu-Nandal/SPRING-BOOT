package com.example.jpademo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepositpory extends JpaRepository<UserClassSpringBoot, Long> { // <repo name , prime key datatype>
}

/* this is one repo for one entity
no. of repo = no. of entity
* */