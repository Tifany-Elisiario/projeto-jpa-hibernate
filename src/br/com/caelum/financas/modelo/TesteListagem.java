package br.com.caelum.financas.modelo;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.TypedQuery;


public class TesteListagem {

	public static void main(String[] args) {
		
		EntityManager em = JPAUtil.getEntityManager();
		
		TypedQuery<Conta> query = em.createQuery("select c from Conta c order by c.titular", Conta.class);
		
		List<Conta> lista = query.getResultList();
		 
		for (Conta conta : lista) {
			
			System.out.println("Titular:" + conta.getTitular());
		}
		
		em.close();
	}

}
