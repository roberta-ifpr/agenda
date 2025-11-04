package br.edu.ifpr.agenda.controller;

import java.util.ArrayList;

import br.edu.ifpr.agenda.model.Contato;
import br.edu.ifpr.agenda.model.dao.ContatoDAO;

public class ContatoController {
    ContatoDAO dao;

    public ContatoController(){
        this.dao = new ContatoDAO();
    }

    public void cadastrarContato(Contato contato){
        if(contato.getNome()==null || contato.getNome().isEmpty()){
            System.err.println("nome não pode ser vazio");
            return;
        }

        dao.insert(contato);
    }

    public void atualizarContato(Contato contato){
        if(contato.getNome()==null || contato.getNome().isEmpty()){
            System.err.println("nome não pode ser vazio");
            return;
        }
        if(contato.getId() <= 0){
            System.err.println("id inválido");
            return;
        }

        dao.update(contato);
    }

    public void excluirContato(int id){
        if(id <= 0){
            System.err.println("id inválido");
            return;
        }

        dao.delete(id);
    }

    public ArrayList<Contato> listarContatos(){
        return dao.select();
    }

}
