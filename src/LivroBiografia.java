public class LivroBiografia extends Livro {
    private String personalidade;

    public LivroBiografia(String titulo, String autor, int anoPublicacao, double precoBase, String personalidade) {
        super(titulo, autor, anoPublicacao, precoBase);
        this.personalidade = personalidade;
    }

    @Override
    public String exibirDetalhes() {
        return super.exibirDetalhes() +
                "\nPersonalidade: " + personalidade;
    }
}
