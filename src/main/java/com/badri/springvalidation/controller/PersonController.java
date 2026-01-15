package com.badri.springvalidation.controller;

import com.badri.springvalidation.dto.Person;
import com.badri.springvalidation.repository.PersonRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
@RequiredArgsConstructor
public class PersonController {

    private final PersonRepository personRepository;

    @GetMapping("/persons/new")
    public String showForm(Model model) {
        model.addAttribute("person", new Person());
        return "person-form";
    }

    @PostMapping("/persons")
    public String createPerson(@Valid @ModelAttribute("person") Person person,
                               BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            return "person-form";
        }

        personRepository.save(person);
        return "redirect:/persons";
    }

    @GetMapping("/persons")
    public String listPersons(Model model) {
        model.addAttribute("persons", personRepository.findAll());
        return "person-list";
    }

}
