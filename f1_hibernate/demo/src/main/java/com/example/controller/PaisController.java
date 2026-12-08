package com.example.controller;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import com.example.Pais;
import org.hibernate.Transaction;

public class PaisController {
    private SessionFactory factory;

    public PaisController(SessionFactory factory){
        this.factory = factory;
    }
    public void salvar(String nome, String continente){
        Session session = factory.openSession();
        Transaction transaction =null;
        try{
            transaction = session.beginTransaction();
            Pais novoPais = new Pais();
            novoPais.setNomepais(nome);
            novoPais.setContinente(continente);
            session.persist(novoPais);
            transaction.commit();
        }catch (Exception e){
            if(transaction !=null) transaction.rollback();
            throw new RuntimeException("erro ao salvar");
        }finally{
            session.close();
        }
    }

    
}
