package com.example.controller;
import com.example.Equipe;
import com.example.Pais;
import org.hibernate.*;
import java.util.List;

public class EquipeController {
    private SessionFactory factory;
    public EquipeController(SessionFactory factory) {
        this.factory = factory;
    }
    public void salvar(String nome, String fornecedorMotor, Pais pais){
        Session session = factory.openSession();
        Transaction transaction = null;
        try{
            transaction = session.beginTransaction();
            Equipe e = new Equipe();
            e.setNome(nome);
            e.setFornecedormotor(fornecedorMotor);
            e.setPais(pais);
            session.persist(e);
            transaction.commit();
        }catch(Exception e){
            if(transaction != null){
                transaction.rollback();
            }
            throw new RuntimeException("Erro ao salvar equipe: ", e);
        }finally{
            session.close();
        }
    }
        public List<Pais> buscarPaises(){
            try(Session session = factory.openSession()){
                return session.createQuery("from Pais", Pais.class).getResultList();

        }
    }
}
