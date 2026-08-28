package org.lessons.java.pizzeria.controllers;

import java.util.List;

import org.lessons.java.pizzeria.model.Pizza;
import org.lessons.java.pizzeria.repository.PizzaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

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

}
