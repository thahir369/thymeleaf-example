package com.helloworld.controller;


import com.helloworld.model.UserForm;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.Arrays;
import java.util.List;

@Controller
public class FormController {


    @GetMapping("/register")
    public String registerForm(Model model) {

        UserForm userForm = new UserForm();
        model.addAttribute("userForm", userForm);

        List<String> listProfessions= Arrays.asList("Developer","Tester","Architect");
        model.addAttribute("listProfessions",listProfessions);

        return "register-form";
    }

    @PostMapping("/register/save")
    public String saveRegisterForm(Model model, @ModelAttribute("userForm") UserForm userForm){

        model.addAttribute("userFormData",userForm);
        return "register-success";

    }
}
