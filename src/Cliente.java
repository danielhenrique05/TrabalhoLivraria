public class Cliente {
    private String nome;
    private String email;
    private double saldoCarteira;

    public Cliente(String nome, String email, double saldoCarteira){
        this.nome = nome;
        this.email = email;
        this.saldoCarteira = saldoCarteira;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public double getSaldoCarteira() {
        return saldoCarteira;
    }

    public void setSaldoCarteira(double saldoCarteira) {
        this.saldoCarteira = saldoCarteira;
    }
}
