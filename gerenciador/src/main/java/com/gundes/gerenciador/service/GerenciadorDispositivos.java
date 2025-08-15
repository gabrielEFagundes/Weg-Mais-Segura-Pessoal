package com.gundes.gerenciador.service;

import com.gundes.gerenciador.domain.Dispositivo;
import com.gundes.gerenciador.domain.Logs;
import com.gundes.gerenciador.repository.DispositivoRepository;
import com.gundes.gerenciador.repository.LogsRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class GerenciadorDispositivos {

    private Dispositivo dispositivo;
    private DispositivoRepository dispositivoRepository;
    private LogsRepository logsRepository;

    public List<Dispositivo> listarDispositivos() {
        return dispositivoRepository.findAll();
    }

    public List<Logs> listarLogsAtualizacao(){
        return logsRepository.findAll();
    }
}
