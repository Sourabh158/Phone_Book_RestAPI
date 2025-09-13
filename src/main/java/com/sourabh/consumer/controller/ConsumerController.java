package com.sourabh.consumer.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.sourabh.consumer.entity.ConsumerEntity;
import com.sourabh.consumer.service.ConsumerService;

@Controller
public class ConsumerController {

    @Autowired
    private ConsumerService service;

    @GetMapping("/")
    public String getIndexPage(Model model) {
        model.addAttribute("contacts", new ConsumerEntity());
        model.addAttribute("getAllContacts", service.getAllContacts());
        return "index";
    }

    @PostMapping("/save")
    public String saveContactDetails(@ModelAttribute("contacts") ConsumerEntity contacts) {
        service.saveContactDetails(contacts);
        return "redirect:/"; // auto refresh with updated list
    }

    @GetMapping("/edit/{id}")
    public String getById(@PathVariable Integer id, Model model) {
        ConsumerEntity contacts = service.getById(id);
        model.addAttribute("contacts", contacts);
        model.addAttribute("getAllContacts", service.getAllContacts());
        return "index";
    }

    @GetMapping("/delete/{id}")
    public String deleteById(@PathVariable Integer id) {
        service.deleteById(id);
        return "redirect:/";
    }
}
