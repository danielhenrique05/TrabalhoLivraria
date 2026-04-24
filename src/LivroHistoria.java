public class LivroHistoria extends Livro {
    private String periodoHistorico;

    public LivroHistoria(String titulo, String autor, int anoPublicacao, double precoBase, String periodoHistorico) {
        super(titulo, autor, anoPublicacao, precoBase);
        this.periodoHistorico = periodoHistorico;
    }

    @Override
    public String exibirDetalhes() {
        return super.exibirDetalhes() +
                "\nPeriodo historico: " + periodoHistorico;
    }
}
