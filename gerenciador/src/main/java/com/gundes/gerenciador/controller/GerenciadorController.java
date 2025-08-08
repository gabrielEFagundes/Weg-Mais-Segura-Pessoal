package com.gundes.gerenciador.controller;

import com.gundes.gerenciador.service.GerenciadorDispositivos;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.stereotype.Controller; // renderiza os templates do HTML
import org.springframework.ui.Model;

@Controller
@RequestMapping("/gerenciador")
public class GerenciadorController {

    @Autowired // injeta automaticamente as dependências
    private GerenciadorDispositivos gerenciadorDispositivos;

    @GetMapping
    public String dispositivoPost(
            @RequestParam(value = "nome", defaultValue = "nenhum") String nome,
            @RequestParam(value = "ativo", defaultValue = "false") boolean ativo,
            Model model
    ){
        gerenciadorDispositivos.conectar(nome, ativo);

        return gerenciadorDispositivos.dispositivoConectado(model);
    }

}
