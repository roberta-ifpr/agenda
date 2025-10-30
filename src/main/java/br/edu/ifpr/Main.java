package br.edu.ifpr;

import br.edu.ifpr.controller.ContatoController;
import br.edu.ifpr.model.Contato;

public class Main {
    public static void main(String[] args) {
        System.out.println("Testando");
        Contato contato = new Contato();
        ContatoController controller = new ContatoController();

        contato.setNome("Luke Skywalker");
        contato.setCelular("(45)99999-9999");
        contato.setEmail("lskywalker.gmail.com");
        controller.cadastrarContato(contato);
        
    }
}