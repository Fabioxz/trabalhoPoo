
public class Main {

    public static void main(String[] args) {

        String usuarioCorreto = "Richard67";
        String senhaCorreta = "R6767";

        boolean login = false;

        for (int tentativas = 3; tentativas > 0 && !login; tentativas--) {

            System.out.print("Usuário: ");
            String usuario = Impressora.input.nextLine();

            System.out.print("Senha: ");
            String senha = Impressora.input.nextLine();

            if (usuario.equals(usuarioCorreto) && senha.equals(senhaCorreta)) {
                login = true;
                System.out.println("Login feito com sucesso!");
            } else {
                System.out.println("Usuário ou senha incorretos.");
                System.out.println("Tentativas restantes: " + (tentativas - 1));
            }
        }

        if (login) {
            try {
                Menu.menuImpressora();
            } catch (Exception e) {
                System.out.println("Erro ao executar o menu: " + e.getMessage());
                e.printStackTrace();
            }
        } else {
            System.out.println("Tentativas esgotadas. Saindo...");
        }
    }
}
