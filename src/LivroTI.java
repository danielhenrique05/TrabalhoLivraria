public class LivroTI extends Livro {
    private String linguagemPrincipal;

    public LivroTI(String titulo, String autor, int anoPublicacao, double precoBase, String linguagemPrincipal) {
        super(titulo, autor, anoPublicacao, precoBase);
        this.linguagemPrincipal = linguagemPrincipal;
    }

    @Override
    public String exibirDetalhes() {
        return super.exibirDetalhes() +
                "\nLinguagem principal: " + linguagemPrincipal;
    }

    @Override
    public double calcularPrecoVenda() {
        return getPrecoBase() * 0.85;
    }
}
