package br.com.projeto;

import br.com.projeto.dao.UsuarioDAO;
import br.com.projeto.model.Usuario;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Cadastro de Usuário ===");

        System.out.print("Digite o nome: ");
        String nome = scanner.nextLine();

        System.out.print("Digite o email: ");
        String email = scanner.nextLine();

        Usuario usuario = new Usuario(nome, email);

        UsuarioDAO dao = new UsuarioDAO();
        dao.salvar(usuario);

        scanner.close();
    }
}