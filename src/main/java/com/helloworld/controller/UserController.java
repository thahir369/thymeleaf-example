package com.helloworld.controller;


import com.helloworld.model.User;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.ArrayList;
import java.util.List;

@Controller
public class UserController {


    @GetMapping("/variable-expressions")
    public String variableExpressions(Model model) {

        User user = User.builder().name("Thahir")
                .role("Admin")
                .email("abc@gmail.com").gender("male").build();

        model.addAttribute("user", user);
        return "variable-expressions";
    }

    @GetMapping("/selection-expressions")
    public String selectionExpressions(Model model) {

        User user = User.builder().name("Thahir")
                .role("Admin")
                .email("abc@gmail.com").gender("male").build();

        model.addAttribute("user", user);
        return "selection-expressions";
    }

    @GetMapping("/message-expressions")
    public String messageExpressions() {
        return "message-expressions";
    }

    @GetMapping("/link-expressions")
    public String linkExpressions(Model model) {
        model.addAttribute("id",1);
        return "link-expressions";
    }

    @GetMapping("/fragment-expressions")
    public String fragmentExpressions() {
        return "fragment-expressions";
    }

    @GetMapping("/users")
    public String getAllUsers(Model model){
        List<User> userList=new ArrayList<>();
        User user1 = User.builder().name("Thahir")
                .role("Admin")
                .email("abc@gmail.com").gender("male").build();

        User user2 = User.builder().name("sai")
                .role("user")
                .email("sai@gmail.com").gender("male").build();

        User user3 = User.builder().name("Jaggu")
                .role("user")
                .email("jaggu@gmail.com").gender("male").build();

        User user4 = User.builder().name("Pavan")
                .role("user")
                .email("pavan@gmail.com").gender("male").build();

        userList.add(user1);
        userList.add(user2);
        userList.add(user3);
        userList.add(user4);

        model.addAttribute("users", userList);
        return "users";
    }

    @GetMapping("/if-unless")
    public String ifUnless(Model model){
        List<User> userList=new ArrayList<>();
        User user1 = User.builder().name("Thahir")
                .role("admin")
                .email("abc@gmail.com").gender("male").build();

        User user2 = User.builder().name("sai")
                .role("user")
                .email("sai@gmail.com").gender("male").build();

        User user3 = User.builder().name("Jaggu")
                .role("user")
                .email("jaggu@gmail.com").gender("male").build();

        User user4 = User.builder().name("Pavan")
                .role("user")
                .email("pavan@gmail.com").gender("male").build();

        userList.add(user1);
        userList.add(user2);
        userList.add(user3);
        userList.add(user4);

        model.addAttribute("users", userList);
        return "if-unless";
    }

    @GetMapping("/switch-case")
    public String switchCase(Model model) {

        User user = User.builder().name("Thahir")
                .role("guest")
                .email("abc@gmail.com").gender("male").build();

        model.addAttribute("user", user);
        return "switch-case";
    }
}
