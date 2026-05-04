package org.example.dgnl003.controller;


import org.example.dgnl003.entity.KeyboardPart;
import org.example.dgnl003.repository.ComponentRepository;
import org.example.dgnl003.service.KeyboardPartService;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller

public class KeyboardController {
    @Autowired
    private KeyboardPartService partService;

    @Autowired
    private ComponentRepository componentRepo;

    private final String UPLOAD_DIR = "uploads/";

    @GetMapping("/")
    public String list(Model model, @RequestParam(defaultValue = "0") int page) {
        Page<KeyboardPart> parts = partService.getAll(page);
        model.addAttribute("parts", parts);
        model.addAttribute("currentPage", page);
        return "list";
    }

    @GetMapping("/add")
    public String add(Model model) {
        model.addAttribute("part", new KeyboardPart());
        model.addAttribute("categories", componentRepo.findAll());
        return "form";
    }

    @PostMapping("/save")
    public String save(KeyboardPart part) {
        partService.save(part);
        return "redirect:/";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        partService.delete(id);
        return "redirect:/";
    }

    @GetMapping("/edit/{id}")
    public String edit(@PathVariable Long id, Model model) {
        model.addAttribute("part", partService.findById(id));
        model.addAttribute("categories", componentRepo.findAll());
        return "form";
    }
}
