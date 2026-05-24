// package com.trackmint.trackmint.controller;

// import com.trackmint.trackmint.entity.User;
// import com.trackmint.trackmint.service.UserService;
// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.web.bind.annotation.*;

// @RestController
// @RequestMapping("/users")
// @CrossOrigin("*")
// public class UserController {

//     @Autowired
//     private UserService userService;

//     // Register API
//     @PostMapping("/register")
//     public User registerUser(@RequestBody User user) {
//         return userService.registerUser(user);
//     }

//     // Login API
//     @PostMapping("/login")
//     public User loginUser(@RequestBody User user) {
//         return userService.loginUser(user.getEmail(), user.getPassword());
//     }
// }


package com.trackmint.trackmint.controller;

import com.trackmint.trackmint.entity.User;
import com.trackmint.trackmint.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")
@CrossOrigin("*")
public class UserController {

    @Autowired
    private UserService userService;

    // REGISTER
    @PostMapping("/register")
    public User registerUser(@RequestBody User user) {
        return userService.registerUser(user);
    }

    // LOGIN
    @PostMapping("/login")
    public User loginUser(@RequestBody User user) {
        return userService.loginUser(user.getEmail(), user.getPassword());
    }
}