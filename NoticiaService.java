import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Repositório e serviço de análise de notícias.
 *
 * Responsável por:
 * - Armazenar as notícias cadastradas
 * - Analisar automaticamente a confiabilidade de uma notícia
 * - Cadastrar notícias com classificação manual ou automática
 */
public class NoticiaService {

    /** Classificação para notícias sem indícios de falsidade. */
    public static final String CLASSIFICACAO_CONFIAVEL = "confiavel";

    /** Classificação para notícias com um indício de falsidade. */
    public static final String CLASSIFICACAO_DUVIDOSA = "duvidosa";

    /** Classificação para notícias com dois ou mais indícios de falsidade. */
    public static final String CLASSIFICACAO_FALSA = "falsa";

    /** Tamanho mínimo (em caracteres) para que o texto não seja penalizado na análise. */
    private static final int TAMANHO_MINIMO_TEXTO = 10;

    private final List<Noticia> noticias = new ArrayList<>();

    /**
     * Cadastra uma notícia com classificação fornecida manualmente.
     * Se a classificação for nula ou vazia, utiliza "duvidosa" como padrão.
     *
     * @param texto         Texto da notícia. Não pode ser nulo ou vazio.
     * @param classificacao Classificação informada pelo usuário.
     * @throws IllegalArgumentException se o texto for nulo ou vazio.
     */
    public void cadastrarComClassificacaoManual(String texto, String classificacao) {
        validarTexto(texto);

        String classificacaoFinal = isTextoValido(classificacao)
                ? classificacao
                : CLASSIFICACAO_DUVIDOSA;

        noticias.add(new Noticia(texto, classificacaoFinal));
    }

    /**
     * Cadastra uma notícia com classificação gerada automaticamente pela análise.
     *
     * @param texto Texto da notícia. Não pode ser nulo ou vazio.
     * @throws IllegalArgumentException se o texto for nulo ou vazio.
     */
    public void cadastrarComClassificacaoAutomatica(String texto) {
        validarTexto(texto);
        String classificacao = analisarConfiabilidade(texto);
        noticias.add(new Noticia(texto, classificacao));
    }

    /**
     * Analisa o texto de uma notícia e retorna sua classificação de confiabilidade.
     *
     * Critérios de penalização (cada critério soma 1 ponto de suspeita):
     * - Ausência da palavra "FONTE"
     * - Presença de "!!!" (linguagem sensacionalista)
     * - Presença da palavra "URGENTE" (linguagem alarmista)
     * - Texto com menos de 10 caracteres
     *
     * Resultado:
     * - 0 pontos: "confiavel"
     * - 1 ponto:  "duvidosa"
     * - 2+ pontos: "falsa"
     *
     * @param texto Texto a ser analisado.
     * @return Classificação resultante da análise.
     */
    public String analisarConfiabilidade(String texto) {
        int pontosDeSuspeita = 0;

        if (!texto.contains("FONTE")) {
            pontosDeSuspeita++;
        }
        if (texto.contains("!!!")) {
            pontosDeSuspeita++;
        }
        if (texto.contains("URGENTE")) {
            pontosDeSuspeita++;
        }
        if (texto.length() < TAMANHO_MINIMO_TEXTO) {
            pontosDeSuspeita++;
        }

        if (pontosDeSuspeita == 0) {
            return CLASSIFICACAO_CONFIAVEL;
        } else if (pontosDeSuspeita == 1) {
            return CLASSIFICACAO_DUVIDOSA;
        } else {
            return CLASSIFICACAO_FALSA;
        }
    }

    /**
     * Retorna uma cópia imutável da lista de notícias cadastradas.
     *
     * @return Lista de notícias.
     */
    public List<Noticia> listarNoticias() {
        return Collections.unmodifiableList(noticias);
    }

    /**
     * Lança exceção se o texto for nulo ou vazio.
     *
     * @param texto Texto a validar.
     * @throws IllegalArgumentException se o texto for inválido.
     */
    private void validarTexto(String texto) {
        if (!isTextoValido(texto)) {
            throw new IllegalArgumentException("O texto da notícia não pode ser vazio.");
        }
    }

    /**
     * Verifica se uma string é não-nula e não-vazia.
     *
     * @param valor String a verificar.
     * @return true se válida, false caso contrário.
     */
    private boolean isTextoValido(String valor) {
        return valor != null && !valor.trim().isEmpty();
    }
}
