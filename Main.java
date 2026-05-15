import java.util.Scanner;

/**
 * Ponto de entrada do Sistema de Monitoramento de Fake News e Qualidade da Informação.
 *
 * Inicializa as dependências e delega a execução à interface de menu.
 *
 * Estrutura do projeto:
 * - Noticia.java        : modelo de dados
 * - NoticiaService.java : lógica de negócio e análise
 * - MenuInterface.java  : interface com o usuário (linha de comando)
 * - Main.java           : ponto de entrada
 */
public class Main {

    public static void main(String[] args) {
        NoticiaService service = new NoticiaService();
        Scanner scanner = new Scanner(System.in);
        MenuInterface menu = new MenuInterface(service, scanner);

        menu.executar();

        scanner.close();
    }
}
