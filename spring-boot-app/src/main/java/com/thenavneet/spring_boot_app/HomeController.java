package com.thevarungupta.spring.boot.app;

import org.springframework.web.bind.annotation.*;

@RestController
public class HomeController {

//    @RequestMapping(path = "/", method = RequestMethod.GET)
    @GetMapping("/hello")
    public String hello(){
        return "Hello World!";
    }

    @GetMapping("/hello/{firstName}")
    public String helloWithFirstName(@PathVariable("firstName") String firstName){
        return "Hello " + firstName;
    }

    @GetMapping("/hello/{firstName}/{lastName}")
    public String helloWithFullName(@PathVariable("firstName") String firstName,
                                    @PathVariable("lastName") String lastName){
        return "Hello " + firstName + " " + lastName;
    }
}
