import java.util.ArrayList;
import java.util.List;

public class CarrinhoCompras {
    private Cliente cliente;
    private List<Livro> itens;

    public CarrinhoCompras(Cliente cliente) {
        this.cliente = cliente;
        this.itens = new ArrayList<>();
    }

    public Cliente getCliente() {
        return cliente;
    }

    public List<Livro> getItens() {
        return itens;
    }

    public void adicionarLivro(Livro livro) {
        itens.add(livro);
    }

    public void adicionarLivro(List<Livro> livros) {
        itens.addAll(livros);
    }

    public double calcularTotal() {
        double total = 0;

        for (Livro livro : itens) {
            total += livro.calcularPrecoVenda();
        }

        return total;
    }

    public void finalizarCompra() {
        double total = calcularTotal();

        if (cliente.getSaldoCarteira() < total) {
            throw new IllegalStateException("Saldo insuficiente para finalizar a compra.");
        }

        cliente.setSaldoCarteira(cliente.getSaldoCarteira() - total);
    }
}
