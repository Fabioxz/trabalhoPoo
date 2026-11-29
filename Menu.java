
import java.io.IOException;

public class Menu {

    static Impressora impressora = new Impressora();

    static void menuImpresso() {
        System.out.println();
        System.out.println("-- MENU DA IMPRESSORA --");
        System.out.println("1 - Configurar conexão");
        System.out.println("2 - Abrir conexão");
        System.out.println("3 - Fechar conexão");
        System.out.println("4 - Imprimir texto");
        System.out.println("5 - Imprimir QR Code");
        System.out.println("6 - Imprimir código de barras");
        System.out.println("7 - Imprimir XML SAT");
        System.out.println("8 - Imprimir XML de cancelamento SAT");
        System.out.println("9 - Abrir gaveta");
        System.out.println("10 - Sinal sonoro");
        System.out.println("11 - Avançar papel");
        System.out.println("12 - Status do papel");
        System.out.println("13 - Ativar modo página");
        System.out.println("14 - Ativar modo padrão");
        System.out.println("15 - Limpar buffer");
        System.out.println("0 - Sair");
    }

    static void menuImpressora() throws IOException {

        while (true) {
            menuImpresso();

            int opc = Impressora.lerInteiro("Digite a opção desejada: ");

            if (opc == 0) {
                if (Impressora.conexaoAberta) {
                    impressora.fecharConexao();
                }

                System.out.println("Saindo...");
                break;
            }

            switch (opc) {
                case 1:
                    impressora.configurarImpressora();
                    break;

                case 2:
                    impressora.abrirConexao();
                    break;

                case 3:
                    impressora.fecharConexao();
                    break;

                case 4:
                    impressora.impressaoTexto();
                    break;

                case 5:
                    impressora.impressaoQRCode();
                    break;

                case 6:
                    impressora.impressaoCodigoBarras();
                    break;

                case 7:
                    impressora.imprimirXMLSAT();
                    break;

                case 8:
                    impressora.imprimirXMLCancelamento();
                    break;

                case 9:
                    impressora.abrirGaveta();
                    break;

                case 10:
                    impressora.sinalSonoro();
                    break;

                case 11:
                    impressora.avancarPapel();
                    break;

                case 12:
                    impressora.statusPapel();
                    break;

                case 13:
                    impressora.modoPagina();
                    break;

                case 14:
                    impressora.modoPadrao();
                    break;

                case 15:
                    impressora.limpaBuffer();
                    break;

                default:
                    System.out.println("Opção inválida!");
            }
        }
    }
}
