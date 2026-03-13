package maven.exercicio2;

import java.util.List;

import dao.DAO;
import dao.JogosDAO;
import model.Jogo;

public class Principal {
	
	public static void main(String[] args) throws Exception {
		
		JogosDAO jogosDAO = new JogosDAO();
		
		System.out.println("\n\n==== Inserir jogo === ");
		Jogo jogo = new Jogo(1, "God of War", "PS2", 9.9, 10.2);
		if(jogosDAO.insert(jogo) == true) {
			System.out.println("Inserção com sucesso -> " + jogo.toString());
		}
		
		System.out.println("\n\n==== Testando autenticação ===");
		System.out.println("Jogo (" + jogo.getNome() + "): " + jogosDAO.autenticar("God of War", "God of War"));
			
		System.out.println("\n\n==== Mostrar jogos de Playstation2 === ");
		List<Jogo> jogos = jogosDAO.getPlatPS2();
		for (Jogo u: jogos) {
			System.out.println(u.toString());
		}

		System.out.println("\n\n==== Atualizar Plataforma (código (" + jogo.getCodigo() + ") === ");
		jogo.setPlat(DAO.toMD5("God of War"));
		jogosDAO.update(jogo);
		
		System.out.println("\n\n==== Testando autenticação ===");
		System.out.println("Jogo (" + jogo.getNome() + "): " + jogosDAO.autenticar("God of War", DAO.toMD5("God of War")));		
		
		System.out.println("\n\n==== Invadir usando SQL Injection ===");
		System.out.println("Jogo (" + jogo.getNome() + "): " + jogosDAO.autenticar("God of War", "x' OR 'x' LIKE 'x"));

		System.out.println("\n\n==== Mostrar jogos ordenados por código === ");
		jogos = jogosDAO.getOrderByCodigo();
		for (Jogo u: jogos) {
			System.out.println(u.toString());
		}
		
		System.out.println("\n\n==== Excluir jogo (código " + jogo.getCodigo() + ") === ");
		jogosDAO.delete(jogo.getCodigo());
		
		System.out.println("\n\n==== Mostrar jogos ordenados por nome === ");
		jogos = jogosDAO.getOrderByNome();
		for (Jogo u: jogos) {
			System.out.println(u.toString());
		}
	}
}