
import java.util.Scanner;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

public class Impressora {

    static boolean conexaoAberta = false;
    static boolean conexaoConfigurada = false;

    static int tipo;
    static String modelo;
    static String conexao;
    static int parametro;

    static Scanner input = new Scanner(System.in);

    // Leitura segura de números
    static int lerInteiro(String mensagem) {
        while (true) {
            System.out.print(mensagem);

            try {
                return Integer.parseInt(input.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Digite um número válido!");
            }
        }
    }

    // Configuração da impressora
    void configurarImpressora() {
        if (conexaoAberta) {
            System.out.println("Feche a conexão antes de configurar novamente.");
            return;
        }

        tipo = lerInteiro("Digite o tipo de conexão (1 a 4): ");

        if (tipo < 1 || tipo > 4) {
            System.out.println("Tipo de conexão inválido!");
            conexaoConfigurada = false;
            return;
        }

        System.out.print("Digite o modelo: ");
        modelo = input.nextLine().trim();

        System.out.print("Digite a conexão: ");
        conexao = input.nextLine().trim();

        parametro = lerInteiro("Digite o parâmetro: ");

        if (modelo.isEmpty() || conexao.isEmpty()) {
            System.out.println("Modelo e conexão não podem ficar vazios.");
            conexaoConfigurada = false;
            return;
        }

        conexaoConfigurada = true;
        System.out.println("Dados armazenados com sucesso!");
    }

    // Abrir conexão
    void abrirConexao() {
        if (conexaoAberta) {
            System.out.println("Já existe uma comunicação aberta!");
            return;
        }

        if (!conexaoConfigurada) {
            System.out.println("Configure a impressora antes de abrir a conexão.");
            return;
        }

        try {
            int ret = ImpressoraDLL.INSTANCE.AbreConexaoImpressora(
                    tipo, modelo, conexao, parametro
            );

            if (ret == 0) {
                conexaoAberta = true;
                System.out.println("Conexão aberta com sucesso!");
            } else {
                System.out.println("Erro ao abrir conexão. Retorno: " + ret);
            }

        } catch (LinkageError e) {
            System.out.println("Erro ao carregar a DLL da impressora.");
            System.out.println("Verifique a pasta Bibliotecas E1 Impressora e a arquitetura do Java.");
            e.printStackTrace();

        } catch (Exception e) {
            System.out.println("Erro ao abrir conexão: " + e.getMessage());
            e.printStackTrace();
        }
    }

    // Impressão de código de barras
    void impressaoCodigoBarras() {
        if (!conexaoAberta) {
            System.out.println("Não existe uma comunicação em aberto.");
            return;
        }

        try {
            String dados = "{A012345678912";

            int ret = ImpressoraDLL.INSTANCE.ImpressaoCodigoBarras(
                    8, dados, 100, 2, 1
            );

            if (ret == 0) {
                int corte = ImpressoraDLL.INSTANCE.Corte(3);

                System.out.println("Código de barras enviado para impressão!");

                if (corte != 0) {
                    System.out.println("Aviso: não foi possível realizar o corte. Retorno: " + corte);
                }
            } else {
                System.out.println("Erro ao imprimir código de barras. Retorno: " + ret);
            }

        } catch (Exception e) {
            System.out.println("Erro na impressão do código de barras: " + e.getMessage());
            e.printStackTrace();
        }
    }

    // Impressão de QR Code
    void impressaoQRCode() {
        if (!conexaoAberta) {
            System.out.println("Não existe uma comunicação em aberto.");
            return;
        }

        try {
            System.out.print("Digite o conteúdo do QR Code: ");
            String dados = input.nextLine();

            int ret = ImpressoraDLL.INSTANCE.ImpressaoQRCode(dados, 4, 2);

            if (ret == 0) {
                ImpressoraDLL.INSTANCE.Corte(3);
                System.out.println("QR Code enviado para impressão!");
            } else {
                System.out.println("Erro ao imprimir QR Code. Retorno: " + ret);
            }

        } catch (Exception e) {
            System.out.println("Erro na impressão do QR Code: " + e.getMessage());
            e.printStackTrace();
        }
    }

    // Sinal sonoro
    void sinalSonoro() {
        if (!conexaoAberta) {
            System.out.println("Não existe uma comunicação em aberto.");
            return;
        }

        try {
            int ret = ImpressoraDLL.INSTANCE.SinalSonoro(2, 50, 5);

            if (ret == 0) {
                System.out.println("Som emitido com sucesso!");
            } else {
                System.out.println("Erro ao emitir som. Retorno: " + ret);
            }

        } catch (Exception e) {
            System.out.println("Erro ao emitir sinal sonoro: " + e.getMessage());
            e.printStackTrace();
        }
    }

    // Impressão de texto
    void impressaoTexto() {
        if (!conexaoAberta) {
            System.out.println("Não existe uma comunicação em aberto.");
            return;
        }

        try {
            System.out.print("Digite o texto que deseja imprimir: ");
            String dados = input.nextLine();

            int quantidade = lerInteiro("Quantas cópias deseja imprimir? ");

            if (quantidade <= 0) {
                System.out.println("Quantidade inválida!");
                return;
            }

            for (int i = 0; i < quantidade; i++) {
                int ret = ImpressoraDLL.INSTANCE.ImpressaoTexto(
                        dados, 0, 0, 0
                );

                if (ret >= 0) {
                    ImpressoraDLL.INSTANCE.Corte(3);
                    System.out.println("Cópia " + (i + 1) + " enviada para impressão!");
                } else {
                    System.out.println("Erro ao imprimir texto. Retorno: " + ret);
                    break;
                }
            }

        } catch (Exception e) {
            System.out.println("Erro ao imprimir texto: " + e.getMessage());
            e.printStackTrace();
        }
    }

    // Modo página
    void modoPagina() {
        if (!conexaoAberta) {
            System.out.println("Não existe uma comunicação em aberto.");
            return;
        }

        try {
            int ret = ImpressoraDLL.INSTANCE.ModoPagina();

            if (ret == 0) {
                System.out.println("Modo página ativado!");
            } else {
                System.out.println("Erro ao ativar o modo página. Retorno: " + ret);
            }

        } catch (Exception e) {
            System.out.println("Erro ao ativar modo página: " + e.getMessage());
            e.printStackTrace();
        }
    }

    // Modo padrão
    void modoPadrao() {
        if (!conexaoAberta) {
            System.out.println("Não existe uma comunicação em aberto.");
            return;
        }

        try {
            int ret = ImpressoraDLL.INSTANCE.ModoPadrao();

            if (ret == 0) {
                System.out.println("Modo padrão ativado!");
            } else {
                System.out.println("Erro ao ativar o modo padrão. Retorno: " + ret);
            }

        } catch (Exception e) {
            System.out.println("Erro ao ativar modo padrão: " + e.getMessage());
            e.printStackTrace();
        }
    }

    // Limpar buffer
    void limpaBuffer() {
        if (!conexaoAberta) {
            System.out.println("Não existe uma comunicação em aberto.");
            return;
        }

        try {
            int ret = ImpressoraDLL.INSTANCE.LimpaBufferModoPagina();

            if (ret == 0) {
                System.out.println("Buffer limpo!");
            } else {
                System.out.println("Erro ao limpar buffer. Retorno: " + ret);
            }

        } catch (Exception e) {
            System.out.println("Erro ao limpar buffer: " + e.getMessage());
            e.printStackTrace();
        }
    }

    // Fechar conexão
    void fecharConexao() {
        if (!conexaoAberta) {
            System.out.println("Não existe uma comunicação em aberto.");
            return;
        }

        try {
            int ret = ImpressoraDLL.INSTANCE.FechaConexaoImpressora();

            if (ret == 0) {
                conexaoAberta = false;
                System.out.println("Conexão encerrada com sucesso!");
            } else {
                System.out.println("Erro ao encerrar conexão. Retorno: " + ret);
            }

        } catch (Exception e) {
            System.out.println("Erro ao fechar conexão: " + e.getMessage());
            e.printStackTrace();
        }
    }

    // Impressão de XML SAT
    void imprimirXMLSAT() {
        if (!conexaoAberta) {
            System.out.println("Não existe uma comunicação em aberto.");
            return;
        }

        try {
            String dados = Files.readString(Paths.get("XMLSAT.xml"));

            int ret = ImpressoraDLL.INSTANCE.ImprimeXMLSAT(dados, 0);

            if (ret == 0) {
                ImpressoraDLL.INSTANCE.Corte(3);
                System.out.println("XML SAT enviado para impressão!");
            } else {
                System.out.println("Erro ao imprimir XML SAT. Retorno: " + ret);
            }

        } catch (IOException e) {
            System.out.println("Não foi possível encontrar ou ler o arquivo XMLSAT.xml.");
            e.printStackTrace();

        } catch (Exception e) {
            System.out.println("Erro ao imprimir XML SAT: " + e.getMessage());
            e.printStackTrace();
        }
    }

    // Impressão de XML de cancelamento SAT
    void imprimirXMLCancelamento() {
        if (!conexaoAberta) {
            System.out.println("Não existe uma comunicação em aberto.");
            return;
        }

        try {
            String dados = Files.readString(Paths.get("CANC_SAT.xml"));

            String assinatura =
                    "Q5DLkpdRijIRGY6YSSNsTWK1TztHL1vD0V1Jc4spo/CEUqICEb9SFy82ym8EhBRZjbh3btsZhF+sjHqEMR159i4agru9x6KsepK/q0E2e5xlU5cv3m1woYfgHyOkWDNcSdMsS6bBh2Bpq6s89yJ9Q6qh/J8YHi306ce9Tqb/drKvN2XdE5noRSS32TAWuaQEVd7u+TrvXlOQsE3fHR1D5f1saUwQLPSdIv01NF6Ny7jZwjCwv1uNDgGZONJdlTJ6p0ccqnZvuE70aHOI09elpjEO6Cd+orI7XHHrFCwhFhAcbalc+ZfO5b/+vkyAHS6CYVFCDtYR9Hi5qgdk31v23w==";

            int ret = ImpressoraDLL.INSTANCE.ImprimeXMLCancelamentoSAT(
                    dados, assinatura, 0
            );

            if (ret == 0) {
                ImpressoraDLL.INSTANCE.Corte(3);
                System.out.println("XML de cancelamento enviado para impressão!");
            } else {
                System.out.println("Erro ao imprimir XML de cancelamento. Retorno: " + ret);
            }

        } catch (IOException e) {
            System.out.println("Não foi possível encontrar ou ler o arquivo CANC_SAT.xml.");
            e.printStackTrace();

        } catch (Exception e) {
            System.out.println("Erro ao imprimir XML de cancelamento: " + e.getMessage());
            e.printStackTrace();
        }
    }

    // Abrir gaveta
    void abrirGaveta() {
        if (!conexaoAberta) {
            System.out.println("Não existe uma comunicação em aberto.");
            return;
        }

        try {
            int ret = ImpressoraDLL.INSTANCE.AbreGavetaElgin(0, 1, 5);

            if (ret == 0) {
                System.out.println("Comando para abrir a gaveta enviado!");
            } else {
                System.out.println("Erro ao abrir gaveta. Retorno: " + ret);
            }

        } catch (Exception e) {
            System.out.println("Erro ao abrir gaveta: " + e.getMessage());
            e.printStackTrace();
        }
    }

    // Avançar papel
    void avancarPapel() {
        if (!conexaoAberta) {
            System.out.println("Não existe uma comunicação em aberto.");
            return;
        }

        try {
            int linhas = lerInteiro("Quantas linhas deseja avançar? ");

            if (linhas <= 0) {
                System.out.println("Quantidade de linhas inválida!");
                return;
            }

            int ret = ImpressoraDLL.INSTANCE.AvancaPapel(linhas);

            if (ret == 0) {
                System.out.println("Papel avançado com sucesso!");
            } else {
                System.out.println("Erro ao avançar papel. Retorno: " + ret);
            }

        } catch (Exception e) {
            System.out.println("Erro ao avançar papel: " + e.getMessage());
            e.printStackTrace();
        }
    }

    // Consultar status do papel
    void statusPapel() {
        if (!conexaoAberta) {
            System.out.println("Não existe uma comunicação em aberto.");
            return;
        }

        try {
            int ret = ImpressoraDLL.INSTANCE.StatusImpressora(3);

            switch (ret) {
                case 5:
                    System.out.println("Papel disponível.");
                    break;

                case 6:
                    System.out.println("Papel acabando.");
                    break;

                case 7:
                    System.out.println("Papel acabou.");
                    break;

                default:
                    System.out.println("Retorno do status da impressora: " + ret);
            }

        } catch (Exception e) {
            System.out.println("Erro ao consultar status do papel: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
