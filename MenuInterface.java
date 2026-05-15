import java.util.List;
import java.util.Scanner;

/**
 * Interface de linha de comando do Sistema de Monitoramento de Fake News.
 *
 * Responsável exclusivamente pela interação com o usuário:
 * exibir menus, ler entradas e apresentar resultados.
 * Toda a lógica de negócio é delegada ao {@link NoticiaService}.
 */
public class MenuInterface {

    private static final String OPCAO_CADASTRAR_MANUAL    = "1";
    private static final String OPCAO_CADASTRAR_AUTOMATICO = "2";
    private static final String OPCAO_LISTAR              = "3";
    private static final String OPCAO_SAIR                = "4";

    private final NoticiaService service;
    private final Scanner scanner;

    /**
     * Cria a interface de menu com o serviço e o scanner fornecidos.
     *
     * @param service Serviço de notícias.
     * @param scanner Scanner para leitura da entrada do usuário.
     */
    public MenuInterface(NoticiaService service, Scanner scanner) {
        this.service = service;
        this.scanner = scanner;
    }

    /**
     * Inicia o loop principal do menu, repetindo até o usuário escolher sair.
     */
    public void executar() {
        boolean continuar = true;

        while (continuar) {
            exibirMenu();
            String opcao = lerEntrada("Escolha uma opcao: ");

            switch (opcao) {
                case OPCAO_CADASTRAR_MANUAL:
                    cadastrarManual();
                    break;
                case OPCAO_CADASTRAR_AUTOMATICO:
                    cadastrarAutomatico();
                    break;
                case OPCAO_LISTAR:
                    listarNoticias();
                    break;
                case OPCAO_SAIR:
                    continuar = false;
                    System.out.println("Encerrando o sistema.");
                    break;
                default:
                    System.out.println("Opcao invalida. Tente novamente.");
            }
        }
    }

    /** Exibe as opções do menu principal. */
    private void exibirMenu() {
        System.out.println("\n=== Sistema de Monitoramento de Fake News ===");
        System.out.println("1 - Cadastrar noticia (classificacao manual)");
        System.out.println("2 - Cadastrar noticia (classificacao automatica)");
        System.out.println("3 - Listar noticias cadastradas");
        System.out.println("4 - Sair");
    }

    /**
     * Fluxo de cadastro com classificação definida manualmente pelo usuário.
     * Valida que o texto não seja vazio antes de tentar cadastrar.
     */
    private void cadastrarManual() {
        String texto = lerEntrada("Digite o texto da noticia: ");

        if (texto.isEmpty()) {
            System.out.println("Erro: o texto nao pode ser vazio.");
            return;
        }

        String classificacao = lerEntrada("Digite a classificacao (confiavel/duvidosa/falsa): ");

        try {
            service.cadastrarComClassificacaoManual(texto, classificacao);
            System.out.println("Noticia cadastrada com sucesso.");
        } catch (IllegalArgumentException e) {
            System.out.println("Erro ao cadastrar: " + e.getMessage());
        }
    }

    /**
     * Fluxo de cadastro com classificação gerada automaticamente pela análise.
     * Exibe ao usuário a classificação atribuída.
     */
    private void cadastrarAutomatico() {
        String texto = lerEntrada("Digite o texto da noticia: ");

        if (texto.isEmpty()) {
            System.out.println("Erro: o texto nao pode ser vazio.");
            return;
        }

        try {
            service.cadastrarComClassificacaoAutomatica(texto);
            // Informa ao usuário qual classificação foi atribuída
            String classificacaoAtribuida = service.analisarConfiabilidade(texto);
            System.out.println("Noticia cadastrada. Classificacao automatica: " + classificacaoAtribuida);
        } catch (IllegalArgumentException e) {
            System.out.println("Erro ao cadastrar: " + e.getMessage());
        }
    }

    /** Lista todas as notícias cadastradas no sistema. */
    private void listarNoticias() {
        List<Noticia> noticias = service.listarNoticias();

        if (noticias.isEmpty()) {
            System.out.println("Nenhuma noticia cadastrada.");
            return;
        }

        System.out.println("\n--- Noticias Cadastradas ---");
        for (int i = 0; i < noticias.size(); i++) {
            Noticia noticia = noticias.get(i);
            System.out.println((i + 1) + ". Texto: " + noticia.getTexto());
            System.out.println("   Classificacao: " + noticia.getClassificacao());
        }
    }

    /**
     * Lê uma linha de entrada do usuário, exibindo o prompt antes.
     * Retorna string vazia se a entrada for nula (fim de stream).
     *
     * @param prompt Mensagem exibida ao usuário.
     * @return Entrada do usuário, sem espaços nas extremidades.
     */
    private String lerEntrada(String prompt) {
        System.out.print(prompt);
        String entrada = scanner.nextLine();
        return entrada != null ? entrada.trim() : "";
    }
}
