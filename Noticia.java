/**
 * Representa uma notícia no sistema de monitoramento de fake news.
 * Cada notícia possui um texto e uma classificação de confiabilidade.
 */
public class Noticia {

    private String texto;
    private String classificacao;

    /**
     * Construtor da notícia.
     *
     * @param texto         O conteúdo textual da notícia (não pode ser nulo ou vazio).
     * @param classificacao A classificação da notícia: "confiavel", "duvidosa" ou "falsa".
     */
    public Noticia(String texto, String classificacao) {
        this.texto = texto;
        this.classificacao = classificacao;
    }

    public String getTexto() {
        return texto;
    }

    public String getClassificacao() {
        return classificacao;
    }
}
