package com.gundes.gerenciador.controller;

import com.gundes.gerenciador.repository.LogsRepository;
import com.gundes.gerenciador.service.GerenciadorDispositivos;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@AllArgsConstructor
@RequestMapping("/home")
public class HomePageController {

    private GerenciadorDispositivos gerenciadorDispositivos;

    @GetMapping
    public String homePageLogs(Model model){
        model.addAttribute("logs", gerenciadorDispositivos.listarLogsAtualizacao());
        return "index";
    }

}
