package com.gundes.gerenciador.config;

import com.gundes.gerenciador.domain.Dispositivo;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class GerenciadorConfig {

    /*
    @Bean
    public SDKAWS sdkAWS(){
        return new SDKAWS();
    }

    isso é só pra mapear bibliotecas externas
     */

    @Bean
    public Dispositivo dispositivo(){
        return new Dispositivo();
    }

}
