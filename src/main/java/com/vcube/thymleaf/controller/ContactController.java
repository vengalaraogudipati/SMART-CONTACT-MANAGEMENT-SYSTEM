package com.vcube.thymleaf.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.vcube.thymleaf.model.Contact;
import com.vcube.thymleaf.repository.ContactRepository;

import jakarta.validation.Valid;

@Controller
public class ContactController {

    @Autowired
    private ContactRepository repo;

    /* Show all contacts */
    @GetMapping("/")
    public String viewContacts(Model model) {

        model.addAttribute("contacts", repo.findAll());

        return "index";
    }

    /* Open Add Contact Form */
    @GetMapping("/add")
    public String addContactForm(Model model) {

        model.addAttribute("contact", new Contact());

        return "addContact";
    }

    /* Save Contact */
    @PostMapping("/save")
    public String saveContact(@Valid @ModelAttribute Contact contact,
                              BindingResult result,
                              RedirectAttributes ra) {

        if(result.hasErrors()) {
            return "addContact";
        }

        repo.save(contact);

        ra.addFlashAttribute("msg", "Contact Added Successfully!");

        return "redirect:/";
    }

    /* Delete Contact */
    @GetMapping("/delete/{id}")
    public String deleteContact(@PathVariable int id,
                                RedirectAttributes ra) {

        repo.deleteById(id);

        ra.addFlashAttribute("msg", "Contact Deleted Successfully!");

        return "redirect:/";
    }

    /* Open Edit Page */
    @GetMapping("/edit/{id}")
    public String editContact(@PathVariable int id, Model model) {

        Contact contact = repo.findById(id).orElse(null);

        if(contact == null){
            return "redirect:/";
        }

        model.addAttribute("contact", contact);

        return "editContact";
    }

    /* Update Contact */
    @PostMapping("/update")
    public String updateContact(@Valid @ModelAttribute Contact contact,
                                BindingResult result,
                                RedirectAttributes ra) {

        if(result.hasErrors()){
            return "editContact";
        }

        repo.save(contact);

        ra.addFlashAttribute("msg", "Contact Updated Successfully!");

        return "redirect:/";
    }

    /* Search Contact */
    @GetMapping("/search")
    public String search(@RequestParam String keyword, Model model) {

        List<Contact> contacts =
                repo.findByNameContainingIgnoreCase(keyword);

        model.addAttribute("contacts", contacts);

        return "searchResults";
    }
}