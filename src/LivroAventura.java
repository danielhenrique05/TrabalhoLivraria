public class LivroAventura extends Livro {
    private boolean temMapaIlustrado;

    public LivroAventura(String titulo, String autor, int anoPublicacao, double precoBase, boolean temMapaIlustrado) {
        super(titulo, autor, anoPublicacao, precoBase);
        this.temMapaIlustrado = temMapaIlustrado;
    }

    @Override
    public String exibirDetalhes() {
        return super.exibirDetalhes() +
                "\nTem mapa ilustrado: " + (temMapaIlustrado ? "Sim" : "Nao");
    }

    @Override
    public double calcularPrecoVenda() {
        return getPrecoBase() * 1.10;
    }
}
