package com.example.springkadaiform.controller;

import com.example.springkadaiform.form.ContactForm;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class ContactFormController {

    @GetMapping("/form")
    public String showForm(Model model) {
        if (!model.containsAttribute("contactForm")) {
            model.addAttribute("contactForm", new ContactForm());
        }
        return "contactFormView";
    }

    @PostMapping("/confirm")
    public String showConfirm(@Valid @ModelAttribute ContactForm contactForm, BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            return "contactFormView";
        }
        return "confirmView";
    }
}
