import java.util.List;

public class Main {
    public static void main(String[] args) {
        Cliente c1 = new Cliente("Julio", "julio@ifce.edu.br", 700.0);

        Livro l1 = new LivroTI("Arquitetura Limpa", "Uncle Bob", 2017, 120.0, "Geral");
        Livro l2 = new LivroAventura("O Senhor dos Aneis", "Tolkien", 1954, 80.0, true);
        Livro l3 = new LivroRomance("Orgulho e Preconceito", "Jane Austen", 1813, 50.0, "Romance classico");
        Livro l4 = new LivroFantasia("Harry Potter", "J.K. Rowling", 1997, 60.0, "Mundo Bruxo");
        Livro l5 = new LivroTI("Java Efetivo", "Joshua Bloch", 2018, 150.0, "Java");




        CarrinhoCompras carrinho = new CarrinhoCompras(c1);

        carrinho.adicionarLivro(l1);
        carrinho.adicionarLivro(List.of(l2, l3, l4, l5));

        System.out.println("Total do carrinho: R$ " + String.format("%.2f", carrinho.calcularTotal()));
        carrinho.finalizarCompra();
        System.out.println("Saldo final do cliente: R$ " + String.format("%.2f", c1.getSaldoCarteira()));
    }
}
