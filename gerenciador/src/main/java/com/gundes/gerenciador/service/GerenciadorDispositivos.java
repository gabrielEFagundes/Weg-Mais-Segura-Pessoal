package com.gundes.gerenciador.service;

import com.gundes.gerenciador.domain.Dispositivo;
import com.gundes.gerenciador.repository.DispositivoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.ui.Model;

import java.util.List;

@Service
@RequiredArgsConstructor
public class GerenciadorDispositivos {

    private Dispositivo dispositivo;
    private DispositivoRepository dispositivoRepository;

    public List<Dispositivo> listarDispositivos(DispositivoRepository dispositivoRepository) {
        return dispositivoRepository.findAll();
    }

    /* Já não é mais útil, só vou deixar aqui de recordação do meu começo.

    public void conectar(String nome, boolean ativo){
        dispositivo.setNome(nome);
        dispositivo.setAtivo(ativo);
    }
     */
}
