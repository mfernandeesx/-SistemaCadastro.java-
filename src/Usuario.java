public record Usuario(String nome, int idade, String email) {

    public void exibirDados() {
        System.out.println("Nome: " + nome);
        System.out.println("Idade: " + idade);
        System.out.println("Email: " + email);
        System.out.println("-----------------------------");
    }
}
