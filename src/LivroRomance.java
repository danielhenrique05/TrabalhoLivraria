public class LivroRomance extends Livro {
    private String subgenero;

    public LivroRomance(String titulo, String autor, int anoPublicacao, double precoBase, String subgenero) {
        super(titulo, autor, anoPublicacao, precoBase);
        this.subgenero = subgenero;
    }

    @Override
    public String exibirDetalhes() {
        return super.exibirDetalhes() +
                "\nSubgenero: " + subgenero;
    }

    @Override
    public double calcularPrecoVenda() {
        return getPrecoBase() * 0.95;
    }
}
