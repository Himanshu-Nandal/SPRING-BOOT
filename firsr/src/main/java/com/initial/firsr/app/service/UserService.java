package com.initial.firsr.app.service;

import com.initial.firsr.app.controller.UserController;
import com.initial.firsr.app.exception.UserNotFoundException;
import com.initial.firsr.app.model.User;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class UserService {
    private Map<Integer, User> userDb = new HashMap<>();

    private final Logger logger = LoggerFactory.getLogger(UserService.class); // logging can be used anywhere but is generally used in exception handling cases

    public User createUser(User user) {
        logger.info("creating user ... INFO");
        logger.debug("creating user ... DEBUG");
        logger.trace("creating user ... TRACE");
        logger.warn("creating user ... WARN");
        logger.error("creating user ... ERROR");

        userDb.putIfAbsent(user.getId(), user);
//        return ResponseEntity.status(HttpStatus.CREATED).body(user); // HttpStatus – enum that maintains all std status codes
        return user;
    }

    public User updateUser(User user) {
        if(!userDb.containsKey(user.getId())) {
//            throw new IllegalArgumentException("User with Id: " + user.getId() + " doesn't exist"); // generic exception
            throw new UserNotFoundException("User with Id: " + user.getId() + " doesn't exist"); // custom exception
        }
        userDb.put(user.getId(), user);
//        return new ResponseEntity<>(user, HttpStatus.OK);
        return user;
    }

    public boolean deleteUser(int id) {
        if(!userDb.containsKey(id)){
            throw new UserNotFoundException("User with Id: " + id + " doesn't exist");
        }
//        User delUser = userDb.get(id); // if we need to return the deleted user we collect it here before delete and return it
        userDb.remove(id);
//        return new ResponseEntity<>(delUser, HttpStatus.NO_CONTENT);
        return true;
    }

    public List<User> getAllUsers() {
        if(userDb.isEmpty())
            throw new NullPointerException("No users found in db");
        return new ArrayList<>(userDb.values());
    }

    public User getUserById(int id) {
        return userDb.get(id);
    }

    public User getUserOrders(int id, int oId) {
        if(!userDb.containsKey(id)){
            return null;
        }
        return userDb.get(id);
    }

    public List<User> searchUsers(String name, String email) {
        return userDb.values().stream()
                .filter(u -> u.getName().equalsIgnoreCase(name))
                .filter(u -> u.getEmail().equalsIgnoreCase(email))
                .toList();
    }
}

/* LOGGER LEVEL: logging.level.root=<LEVELNAME>
this level decides which level of logs can we view in terminal irrespective of the level called by logger.<level>
jitna lvl logging.level.root provide karega application.properties file mai utna hi access kar sakte hai with logger.<level>
* */
