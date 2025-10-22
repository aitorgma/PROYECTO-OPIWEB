package com.opiweb.app.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;


@Controller
public class LoginController {
   
        // Mostrar la vista del logueo
        @GetMapping("/signin")
        public String showLogin() {
            return "login/signinView";
        }
    
        // Mostrar la vista del deslogueo
        @GetMapping("/signout")
        public String showLogout(Model model) {
            return "login/signoutView";
        }
}
