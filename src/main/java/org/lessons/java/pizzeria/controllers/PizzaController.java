package org.lessons.java.pizzeria.controllers;

import java.util.List;

import org.lessons.java.pizzeria.model.Pizza;
import org.lessons.java.pizzeria.repository.PizzaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@Controller
@RequestMapping("/pizzas")
public class PizzaController {

    @Autowired
    private PizzaRepository repo;

    @GetMapping
    public String index(Model model) {
        List<Pizza> pizze = repo.findAll();
        model.addAttribute("pizze", pizze);
        return "pizzas/index";
    }

    @GetMapping("/filter")
    public String filter(@RequestParam String name, Model model) {
        List<Pizza> pizze = repo.findByNameContainingOrDescriptionContaining(name, name);
        model.addAttribute("pizze", pizze);
        return "pizzas/index";
    }

    @GetMapping("/{id}")
    public String show(@PathVariable Integer id, Model model) {
        Pizza pizza = repo.findById(id).orElse(null);
        model.addAttribute("pizza", pizza);
        return "pizzas/show";
    }

    @GetMapping("/create")
    public String create(Model model) {

        Pizza pizza = new Pizza();
        model.addAttribute("pizza", pizza);

        return "/pizzas/create";
    }

    @PostMapping("/create")
    public String store(@Valid @ModelAttribute("pizza") Pizza pizza, BindingResult bindingResult, Model model) {

        if (bindingResult.hasErrors()) {
            return "/pizzas/create";
        }

        repo.save(pizza);

        return "redirect:/pizzas";
    }

    @GetMapping("/edit/{id}")
    public String edit(@PathVariable Integer id, Model model) {

        Pizza pizza = repo.findById(id).orElse(null);
        model.addAttribute("pizza", pizza);

        return "/pizzas/edit";
    }

    @PostMapping("/edit/{id}")
    public String update(@PathVariable Integer id, @Valid @ModelAttribute("pizza") Pizza pizza,
            BindingResult bindingResult, Model model) {

        if (bindingResult.hasErrors()) {

            return "/pizzas/edit";

        }

        repo.save(pizza);

        return "redirect:/pizzas";
    }

    @PostMapping("/delete/{id}")
    public String postMethodName(@PathVariable Integer id) {

        repo.deleteById(id);

        return "redirect:/pizzas";
    }

}
