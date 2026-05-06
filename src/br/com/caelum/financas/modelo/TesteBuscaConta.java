package br.com.caelum.financas.modelo;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

public class TesteBuscaConta {

	public static void main(String[] args) {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("financas");
		EntityManager em = emf.createEntityManager();

		// Note que NÃO vamos usar o getTransaction().begin() aqui!
		Conta conta = em.find(Conta.class, 1); // Busca o ID 1

		System.out.println("O titular da conta 1 é: " + conta.getTitular());

		em.close();
		emf.close();
	}

}
