import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.regex.Pattern;

public class SistemaCadastro {

    private static final Pattern EMAIL_PATTERN =
            Pattern.compile("^[\\w.-]+@[\\w.-]+\\.[a-zA-Z]{2,}$");
    private static final int IDADE_MAXIMA = 120;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<Usuario> usuarios = new ArrayList<>();

        int opcao;
        do {
            exibirMenu();
            opcao = lerOpcao(scanner);

            switch (opcao) {
                case 1 -> cadastrarUsuario(scanner, usuarios);
                case 2 -> listarUsuarios(usuarios);
                case 0 -> System.out.println("Encerrando o sistema...");
                default -> System.out.println("Opção inválida!");
            }
        } while (opcao != 0);

        scanner.close();
    }

    private static void exibirMenu() {
        System.out.println("===== SISTEMA DE CADASTRO =======");
        System.out.println("1 - Cadastrar usuário");
        System.out.println("2 - Listar usuários");
        System.out.println("0 - Sair");
        System.out.print("Escolha uma opção: ");
    }

    private static int lerOpcao(Scanner scanner) {
        try {
            return Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    private static void cadastrarUsuario(Scanner scanner, List<Usuario> usuarios) {
        System.out.print("Digite o nome: ");
        String nome = scanner.nextLine().trim();
        if (nome.isEmpty()) {
            System.out.println("Nome não pode ser vazio!");
            return;
        }

        System.out.print("Digite a idade: ");
        int idade;
        try {
            idade = Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Idade deve ser um número!");
            return;
        }
        if (idade <= 0 || idade > IDADE_MAXIMA) {
            System.out.println("Idade inválida! Deve ser entre 1 e " + IDADE_MAXIMA + ".");
            return;
        }

        System.out.print("Digite o email: ");
        String email = scanner.nextLine().trim();
        if (!EMAIL_PATTERN.matcher(email).matches()) {
            System.out.println("E-mail inválido!");
            return;
        }

        usuarios.add(new Usuario(nome, idade, email));
        System.out.println("Usuário cadastrado com sucesso!");
    }

    private static void listarUsuarios(List<Usuario> usuarios) {
        if (usuarios.isEmpty()) {
            System.out.println("Nenhum usuário encontrado.");
            return;
        }
        System.out.println("=== LISTA DE USUARIOS ====");
        for (Usuario usuario : usuarios) {
            usuario.exibirDados();
        }
    }
}
