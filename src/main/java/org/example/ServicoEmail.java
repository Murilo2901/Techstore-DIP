package org.example;

import org.example.interfaces.Comunicador;

public class ServicoEmail implements Comunicador {
    @Override
    public void enviar(String mensagem) {
        System.out.println("Enviando E-mail SMTP: " + mensagem);
    }
}

