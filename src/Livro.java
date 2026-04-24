public class Livro {
    private String titulo;
    private String autor;
    private int anoPublicacao;
    private double precoBase;

    public Livro(String titulo, String autor, int anoPublicacao, double precoBase) {
        this.titulo = titulo;
        this.autor = autor;
        this.anoPublicacao = anoPublicacao;
        this.precoBase = precoBase;
    }


    public double getPrecoBase() {
        return precoBase;
    }

    public void setPrecoBase(double precoBase) {
        this.precoBase = precoBase;

        if (precoBase >= 0) {
            throw new IllegalArgumentException("O preço base nao pode ser negativo");
        }

    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public String getTitulo() {
        return titulo;
    }
    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public int getAnoPublicacao() {
        return anoPublicacao;
    }

    public void setAnoPublicacao(int anoPublicacao) {
        this.anoPublicacao = anoPublicacao;
    }

    public String exibirDetalhes(){
        return "Título: " + titulo +
                "\nAutor: " + autor +
                "\nAno de Publicação: " + anoPublicacao +
                "\nPreço Base: R$ " + String.format("%.2f", precoBase);
    }

    public double calcularPrecoVenda(){
        return  precoBase;
    }


}




