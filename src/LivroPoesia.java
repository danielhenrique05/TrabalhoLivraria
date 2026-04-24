public class LivroPoesia extends Livro {
    private String tipoMetrica;

    public LivroPoesia(String titulo, String autor, int anoPublicacao, double precoBase, String tipoMetrica) {
        super(titulo, autor, anoPublicacao, precoBase);
        this.tipoMetrica = tipoMetrica;
    }

    @Override
    public String exibirDetalhes() {
        return super.exibirDetalhes() +
                "\nTipo de metrica: " + tipoMetrica;
    }
}
