public class LivroFantasia extends Livro {
    private String mundoImaginario;

    public LivroFantasia(String titulo, String autor, int anoPublicacao, double precoBase, String mundoImaginario) {
        super(titulo, autor, anoPublicacao, precoBase);
        this.mundoImaginario = mundoImaginario;
    }

    @Override
    public String exibirDetalhes() {
        return super.exibirDetalhes() +
                "\nMundo imaginario: " + mundoImaginario;
    }
}
