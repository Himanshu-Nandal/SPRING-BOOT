package com.initial.firsr;

import com.initial.firsr.app.model.User;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api") // class needs to be controller // gives the class which have different api endpoints the same prefix
public class HelloController {

    @GetMapping("/hello")  // /api/hello
    public String sayHello(){
        return "Hello";
    }

//    @GetMapping("/user") // /api/user
    @RequestMapping(value = "/user", method = RequestMethod.GET)
    public User getUser(){
        return new User(1, "John Doe", "john@example");
    }
}
/*@GetMapping is subsi for @RequestMapping
* RequestMapping is both method lvl and class lvl
* it can support multiple api-methods on a single method/class
* eg: @RequestMapping(value = "/user", method = {RequestMethod.GET, RequestMethod.POST})*/