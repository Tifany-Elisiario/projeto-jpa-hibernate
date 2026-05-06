package br.com.caelum.financas.modelo;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

public class TesteJPA {

	public static void main(String[] args) {

		EntityManagerFactory emf = Persistence.createEntityManagerFactory("financas");
		EntityManager em = emf.createEntityManager();

		//Conta conta = new Conta();
		//conta.setAgencia("1234");
		//.setBanco("Brasil");
		//conta.setNumero("5678");
		//conta.setTitular("Tifany");
		
		Conta conta3 = new Conta();
		conta3.setAgencia("8470");
		conta3.setBanco("Brasil");
		conta3.setNumero("1547");
		conta3.setTitular("João");
		
		
		em.getTransaction().begin();
		//em.persist(conta);
		em.persist(conta3);
		em.getTransaction().commit();
		em.close();
		emf.close();
		
		
	}

}
