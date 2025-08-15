package com.gundes.gerenciador.controller;

import com.gundes.gerenciador.domain.Dispositivo;
import com.gundes.gerenciador.repository.DispositivoRepository;
import com.gundes.gerenciador.service.GerenciadorDispositivos;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@AllArgsConstructor
@RequestMapping
public class FormController {

    private Dispositivo dispositivo;
    private DispositivoRepository dispositivoRepository;

    private GerenciadorDispositivos gerenciadorDispositivos;

    @GetMapping("/form")
    public String formularioDispositivo(Model model){
        model.addAttribute("dispositivo", new Dispositivo());

        return "form-dispositivo";
    }

    @PostMapping("/submit")
    public String addDispositivo(Dispositivo dispositivo){
        dispositivoRepository.save(dispositivo);
        return "index";
    }

    // Listar
    @GetMapping("/connected-devices")
    public String listaDispositivos(Model model){
        model.addAttribute("dispositivos", gerenciadorDispositivos.listarDispositivos());

        return "lista-dispositivo";
    }

}
