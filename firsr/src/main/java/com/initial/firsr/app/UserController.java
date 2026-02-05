package com.initial.firsr.app;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/user")
public class UserController {
    private Map<Integer, User> userDb = new HashMap<>();

    @PostMapping
    public ResponseEntity<User> createUser(@RequestBody User user){ // ResponseEntity – class that Wraps http protocol response + status codes
        userDb.putIfAbsent(user.getId(), user);
//        return ResponseEntity.status(HttpStatus.CREATED).body(user); // HttpStatus – enum that maintains all std status codes
        return new ResponseEntity<>(user, HttpStatus.CREATED);
    }

    @PutMapping
    public ResponseEntity<User> updateUser(@RequestBody User user){

        if(!userDb.containsKey(user.getId())) {
            return ResponseEntity.notFound().build();
        }
        userDb.put(user.getId(), user);
//        return new ResponseEntity<>(user, HttpStatus.OK);
        return ResponseEntity.ok(user);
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

        if(!userDb.containsKey(id)){
            return ResponseEntity.notFound().build();
        }
        User delUser = userDb.get(id);
        userDb.remove(id);
//        return new ResponseEntity<>(delUser, HttpStatus.NO_CONTENT);
        return ResponseEntity.noContent().build();
    }

    @GetMapping
    public List<User> getUsers(){
        return new ArrayList<>(userDb.values());
    }

    @GetMapping("/{id}")
    public ResponseEntity<User> getUsers(@PathVariable int id){
        if(!userDb.containsKey(id)){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(userDb.get(id));
    }

    @GetMapping("/{id}/orders/{orderId}")
    public ResponseEntity<User> getUserOrders(@PathVariable int id, @PathVariable(value = "orderId", required = false) int oId){ // Required is false meaning even if it is not passed in the url, it's fine
        if(!userDb.containsKey(id)){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(userDb.get(id));
    }

    @GetMapping("/search")
    public ResponseEntity<List<User>> searchUsers(@RequestParam(required = false, defaultValue = "Alice") String name,       // Required is false meaning even if it is not passed in the url, it's fine
                                                  @RequestParam(required = false, defaultValue = "@examle") String email) {
        System.out.println(name);
        List<User> users = userDb.values().stream()
                .filter(u -> u.getName().equalsIgnoreCase(name))
                .filter(u -> u.getEmail().equalsIgnoreCase(email))
                .toList();
        return ResponseEntity.ok(users);
    }

    @GetMapping("/info")
    public String getInfo(@RequestHeader("User-Agent") String userAgent){
        return "User Agent: " + userAgent;
    }
}

// wht is need of put and delete when they can be done by post itself
// cauz it clarifies intent on tht url/api. good practice on big app. SECURITY Standpoint
