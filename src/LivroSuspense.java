public class LivroSuspense extends Livro {
    private int nivelClimax;

    public LivroSuspense(String titulo, String autor, int anoPublicacao, double precoBase, int nivelClimax) {
        super(titulo, autor, anoPublicacao, precoBase);
        this.nivelClimax = nivelClimax;
    }

    @Override
    public String exibirDetalhes() {
        return super.exibirDetalhes() +
                "\nNivel de climax: " + nivelClimax;
    }
}
