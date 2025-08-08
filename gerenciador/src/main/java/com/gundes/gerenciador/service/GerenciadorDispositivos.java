package com.gundes.gerenciador.service;

import com.gundes.gerenciador.domain.Dispositivo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.ui.Model;

@Service
public class GerenciadorDispositivos {

    @Autowired
    private Dispositivo dispositivo;

    public String dispositivoConectado(Model model) {
        model.addAttribute("dispositivo", dispositivo.getNome());
        model.addAttribute("ativo", dispositivo.isAtivo());

        return "gerenciador";
    }

    public void conectar(String nome, boolean ativo){
        dispositivo.setNome(nome);
        dispositivo.setAtivo(ativo);
    }
}
