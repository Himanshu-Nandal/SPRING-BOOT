package com.initial.firsr.app.controller;

import com.initial.firsr.app.model.User;
import com.initial.firsr.app.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/user")
public class UserController {
    private UserService userService = new UserService();

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping
    public ResponseEntity<User> createUser(@RequestBody User user){ // ResponseEntity – class that Wraps http protocol response + status codes
        User createdUser = userService.createUser(user);
        return new ResponseEntity<>(createdUser, HttpStatus.CREATED);
    }

    @PutMapping
    public ResponseEntity<User> updateUser(@RequestBody User user){

        User updatedUser = userService.updateUser(user);

//        if(updatedUser == null)
        //without exception handling
//            return ResponseEntity.notFound().build();
        //with exception handling
//            throw new IllegalArgumentException("User with Id: " + user.getId() + " doesn't exist");

        return ResponseEntity.ok(updatedUser); // catches output from service be it exception or normal
    }

    // WAY1
//    @DeleteMapping
//    public String deleteUser(@RequestBody int id){
//
//        if(userDb.containsKey(id)){
//            userDb.remove(id);
//            return "delete successful";
//        } else{
//            return "delete failed";
//        }
//    }

    // WAY2
    @DeleteMapping("/{id}") // dynamic url method // passing data in url
    public ResponseEntity<User> deleteUser(@PathVariable int id){

        boolean deletedUser = userService.deleteUser(id);
        if(!deletedUser)
            return ResponseEntity.notFound().build();
        return ResponseEntity.noContent().build();
    }

    @GetMapping
    public List<User> getAllUsers(){
        return userService.getAllUsers();
    }

    @GetMapping("/{id}")
    public ResponseEntity<User> getUsers(@PathVariable int id){
        User user = userService.getUserById(id);
        if (user == null)
            return ResponseEntity.notFound().build();
        return ResponseEntity.ok(user);
    }

    @GetMapping("/{id}/orders/{orderId}")
    public ResponseEntity<User> getUserOrders(@PathVariable int id, @PathVariable(value = "orderId", required = false) int oId){ // Required is false meaning even if it is not passed in the url, it's fine
        User userOrder = userService.getUserOrders(id, oId);
        if(userOrder == null)
            return ResponseEntity.notFound().build();
        return ResponseEntity.ok(userOrder);
    }

    @GetMapping("/search")
    public ResponseEntity<List<User>> searchUsers(@RequestParam(required = false, defaultValue = "Alice") String name,       // Required is false meaning even if it is not passed in the url, it's fine
                                                  @RequestParam(required = false, defaultValue = "@examle") String email) {
        return ResponseEntity.ok(userService.searchUsers(name, email));
    }

    @GetMapping("/info")
    public String getInfo(@RequestHeader("User-Agent") String userAgent){
        return "User Agent: " + userAgent;
    }


}

// wht is need of put and delete when they can be done by post itself
// cauz it clarifies intent on tht url/api. good practice on big app. SECURITY Standpoint
