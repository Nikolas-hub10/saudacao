package com.senac.saudacao.service;

import com.senac.saudacao.dto.NomeDTO;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class EnviarNomeService {

    @Autowired
    private RabbitTemplate rabbitTemplate;

    @RabbitListener(queues = "provaNikolasPeixoto")
    private void saudacaoNome(NomeDTO nomeDTO){
        System.out.println("Olá"+nomeDTO.getNome()+nomeDTO.getSobrenome());

    }
}
