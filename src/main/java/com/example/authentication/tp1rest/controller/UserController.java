package com.example.authentication.tp1rest.controller;


import com.example.authentication.tp1rest.model.User;
import com.example.authentication.tp1rest.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/api") // optionnel : préfixe pour toutes les routes
public class UserController {

        private final UserService userService;

        @Autowired
        public UserController(UserService userService) {
            this.userService = userService;
        }

        // 🔹 GET /api/user/{id}
        @GetMapping("/user/{p}")
        public User getUser(@PathVariable("p") Integer id) {
            return userService.getUser(id);
        }

        // 🔹 GET /api/users
        @GetMapping("/users")
        public List<User> getUsers() {
            return userService.getAllUsers();
        }

        // 🔹 POST /api/add
        @PostMapping("/add")
        public String addUtilisateur(@RequestBody User user) {
            return userService.addUser(user);
        }

        // 🔹 PUT /api/update/{id}
        @PutMapping("/update/{p}")
        public String updateUser(@PathVariable("p") int id, @RequestBody User user) {
            return userService.updateUser(id, user);
        }
}
