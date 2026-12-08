package com.example;

import java.util.List;

import javax.swing.SwingUtilities;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.example.controller.EquipeController;
import com.example.view.EquipeView;

//import com.mysql.cj.Session;

/**
 * Hello world!
 *
 */
public class App {
    public static void main(String[] args) {
    

        SessionFactory factory = new Configuration()
                .configure("hibernate.cfg.xml")
                .buildSessionFactory();
        EquipeController controller = new EquipeController(factory);

        SwingUtilities.invokeLater(()->{
            new EquipeView(controller).setVisible(true);
        });
    /*        
        try {
            PaisController paiscontroller = new PaisController(factory);
            paiscontroller.salvar("Franca", "Europa");
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            factory.close();
        }
    }
    ***************************************************************************
    
     * try{
     * transaction = session.beginTransaction();
     * // Pais novoPais = new Pais();
     * //novoPais.setNomepais("mexicossss");
     * // novoPais.setContinente("America central");
     * // session.persist(novoPais);
     * Pais pais = new Pais();
     * pais = session.getReference(Pais.class, 1);
     * pais.getNome();
     * Equipe equipe = new Equipe();
     * equipe.setNome("McLaren");
     * equipe.setFornecedormotor("Mercedes sss");
     * equipe.setPais(pais);
     * session.persist(equipe);
     * 
     * // List<Pais> paises = session.createQuery("from Pais",
     * Pais.class).getResultList();
     * // for (Pais p : paises) {
     * // System.out.println("Paises encontrados "+p.getNomepais()+" Continente"+p.
     * getContinente());
     * // }
     * 
     * transaction.commit();
     * }catch (Exception e){
     * e.printStackTrace();
     * }finally{
     * session.close();
     * factory.close();
     * }
     * }
     */
    }
}
