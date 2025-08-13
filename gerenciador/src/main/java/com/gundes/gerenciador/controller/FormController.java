package com.gundes.gerenciador.controller;

import com.gundes.gerenciador.domain.Dispositivo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/gerenciador/form")
public class FormController {

    @Autowired
    private Dispositivo dispositivo;

    @GetMapping
    public String formDispositivo(Model model){
        model.addAttribute("dispositivo", new Dispositivo());

        return "form-dispositivo";
    }

}
