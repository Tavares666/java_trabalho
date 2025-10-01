public class ContaBancaria {
    protected String nomeCliente;
    protected String numConta;
    protected double saldo;
    
    // Construtor
    public ContaBancaria(String nomeCliente, String numConta, double saldoInicial) {
        this.nomeCliente = nomeCliente;
        this.numConta = numConta;
        this.saldo = saldoInicial;
    }
    
    // Getters e Setters
    public String getNomeCliente() {
        return nomeCliente;
    }
    
    public void setNomeCliente(String nomeCliente) {
        this.nomeCliente = nomeCliente;
    }
    
    public String getNumConta() {
        return numConta;
    }
    
    public void setNumConta(String numConta) {
        this.numConta = numConta;
    }
    
    public double getSaldo() {
        return saldo;
    }
    
    // Método para sacar (o saldo não pode ficar negativo)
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
    
    // Método para exibir dados da conta
    public void exibirDadosConta() {
        System.out.println("=== DADOS DA CONTA ===");
        System.out.println("Nome do Cliente: " + nomeCliente);
        System.out.println("Número da Conta: " + numConta);
        System.out.println("Saldo Atual: R$ " + String.format("%.2f", saldo));
        System.out.println("Tipo: Conta Bancária");
        System.out.println("=====================");
    }
}