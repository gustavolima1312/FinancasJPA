package br.com.senac.financasjpa;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import java.time.LocalDate;

public class FinancasJPA {

    public static void main(String[] args) {
        // O nome "Financas" deve ser idêntico ao name no persistence.xml
        EntityManagerFactory fabricaEntidade = Persistence.createEntityManagerFactory("Financas");
        EntityManager manager = fabricaEntidade.createEntityManager();

        try {
            Despesa gasto = new Despesa();
            gasto.setDescricao("Primeira despesa");
            gasto.setValor(10.50);
            gasto.setData(LocalDate.of(2022, 5, 30));

            manager.getTransaction().begin();
            manager.persist(gasto);
            manager.getTransaction().commit();
            
            System.out.println("Salvo com sucesso!");
        } catch (Exception e) {
            if (manager.getTransaction().isActive()) {
                manager.getTransaction().rollback();
            }
            e.printStackTrace();
        } finally {
            manager.close();
            fabricaEntidade.close();
        }
    }
}