public abstract class Conta {
    protected double saldo;
    
    // Construtor
    public Conta(double saldoInicial) {
        this.saldo = saldoInicial;
    }
    
    // Construtor padrão
    public Conta() {
        this.saldo = 0.0;
    }
    
    // Getter para saldo
    public double obterSaldo() {
        return saldo;
    }
    
    // Método para sacar
    public boolean sacar(double valor) {
        if (valor > 0 && valor <= saldo) {
            saldo -= valor;
            System.out.println("Saque de R$ " + String.format("%.2f", valor) + " realizado com sucesso!");
            return true;
        } else if (valor <= 0) {
            System.out.println("Valor inválido para saque!");
            return false;
        } else {
            System.out.println("Saldo insuficiente para realizar o saque!");
            return false;
        }
    }
    
    // Método para depositar
    public boolean depositar(double valor) {
        if (valor > 0) {
            saldo += valor;
            System.out.println("Depósito de R$ " + String.format("%.2f", valor) + " realizado com sucesso!");
            return true;
        } else {
            System.out.println("Valor inválido para depósito!");
            return false;
        }
    }
    
    // Método para exibir informações da conta
    public void exibirInformacoes() {
        System.out.println("=== INFORMAÇÕES DA CONTA ===");
        System.out.println("Saldo: R$ " + String.format("%.2f", saldo));
        System.out.println("Tipo: " + getTipoConta());
        System.out.println("===========================");
    }
    
    // Método abstrato para obter o tipo da conta
    public abstract String getTipoConta();
}
