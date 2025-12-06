package com.tugas5.apotek.controllers;

import com.tugas5.apotek.models.Obat;
import com.tugas5.apotek.services.ObatService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class ObatController {

    @Autowired
    private ObatService obatService;

    @GetMapping("/home")
    public String homePage(Model model) {
        model.addAttribute("listObat", obatService.getAllObat());
        return "home";
    }

    @GetMapping("/add-obat")
    public String addObatPage(Model model) {
        model.addAttribute("obat", new Obat());
        return "add-obat";
    }

    @PostMapping("/save-obat")
    public String saveObat(@ModelAttribute("obat") Obat obat) {
        obatService.saveObat(obat);
        return "redirect:/home";
    }

    @GetMapping("/delete-obat/{id}")
    public String deleteObat(@PathVariable(value = "id") Integer id) {
        obatService.deleteObat(id);
        return "redirect:/home";
    }
}