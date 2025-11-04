package br.com.joaoemanuel.UserRegistration.app;

import br.com.joaoemanuel.UserRegistration.entitie.User;
import org.mindrot.jbcrypt.BCrypt;
import br.com.joaoemanuel.UserRegistration.dao.UserDAO;

import java.time.LocalDate;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        UserDAO userDAO = new UserDAO();

        int opcao = -1;

        while (opcao != 0) {
            System.out.println("=========== MENU ============");
            System.out.println("1 - Cadastrar");
            System.out.println("2 - Deletar Usuário");
            System.out.println("0 - Sair");
            System.out.println("Escolha uma opcao: ");
            opcao = sc.nextInt();
            sc.nextLine();
            switch (opcao) {
                case 1:
                    System.out.println("Digite seu cpf: ");
                    String cpf = sc.nextLine();
                    System.out.println("Digite seu nome: ");
                    String nome = sc.nextLine();
                    System.out.println("Digite seu e-mail: ");
                    String email= sc.nextLine();
                    System.out.println("Digite sua Data de Nascimento(ANO-MÊS-DIA): ");
                    LocalDate dt_nascimento = LocalDate.parse(sc.nextLine());
                    System.out.println("Digite seu senha: ");
                    String senha = sc.nextLine();
                    String senhaHash = BCrypt.hashpw(senha, BCrypt.gensalt());

                    User u = new User(cpf, nome, email, senhaHash, dt_nascimento);
                    userDAO.inserir(u);
                    break;
                case 2:
                    System.out.println("Digite o CPF do usuário que deseja deletar: ");
                    String pk =  sc.nextLine();
                    userDAO.delete(pk);
                case 0:
                    System.out.println("Encerrando o programa...");
                    break;
                default:
                    System.out.println("Opção Inválida!");
            }

        }

    }
}
