package com.gundes.gerenciador.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/gerenciador/mapa")
public class MapaController {

    @GetMapping
    public String mapaDispositivos(Model model) {
        return "mapa-dispositivos";
    }

}
