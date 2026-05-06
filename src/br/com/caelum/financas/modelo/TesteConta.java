package br.com.caelum.financas.modelo;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

public class TesteConta {
	
	public static void main(String[] args) {
		
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("financas");
		EntityManager em = emf.createEntityManager();
		
		em.getTransaction().begin();


		
		Conta conta = em.find(Conta.class, 1);
		conta.setTitular("Tifany Elisiario");
		em.getTransaction().commit();
		em.close();
		
		
		
	}

}
