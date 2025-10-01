public class ContaEspecial extends ContaBancaria {
    private double limite;
    
    // Construtor
    public ContaEspecial(String nomeCliente, String numConta, double saldoInicial, double limite) {
        super(nomeCliente, numConta, saldoInicial);
        this.limite = limite;
    }
    
    // Getter e Setter
    public double getLimite() {
        return limite;
    }
    
    public void setLimite(double limite) {
        this.limite = limite;
    }
    
    // Sobrescrever método sacar com nova lógica (considerando o limite)
    @Override
    public boolean sacar(double valor) {
        if (valor <= 0) {
            System.out.println("Valor inválido para saque!");
            return false;
        }
        
        // Verifica se o valor não excede o saldo + limite
        if (valor <= (saldo + limite)) {
            saldo -= valor;
            System.out.println("Saque de R$ " + String.format("%.2f", valor) + " realizado com sucesso!");
            
            if (saldo < 0) {
                System.out.println("Atenção: Saldo negativo! Utilizando limite especial.");
                System.out.println("Saldo atual: R$ " + String.format("%.2f", saldo));
                System.out.println("Limite disponível: R$ " + String.format("%.2f", limite + saldo));
            }
            return true;
        } else {
            System.out.println("Valor excede o limite disponível!");
            System.out.println("Saldo: R$ " + String.format("%.2f", saldo));
            System.out.println("Limite: R$ " + String.format("%.2f", limite));
            System.out.println("Total disponível: R$ " + String.format("%.2f", saldo + limite));
            return false;
        }
    }
    
    // Método para verificar limite disponível
    public double getLimiteDisponivel() {
        return saldo + limite;
    }
    
    // Sobrescrever método exibirDadosConta para incluir informações do limite
    @Override
    public void exibirDadosConta() {
        System.out.println("=== DADOS DA CONTA ESPECIAL ===");
        System.out.println("Nome do Cliente: " + nomeCliente);
        System.out.println("Número da Conta: " + numConta);
        System.out.println("Saldo Atual: R$ " + String.format("%.2f", saldo));
        System.out.println("Limite: R$ " + String.format("%.2f", limite));
        System.out.println("Limite Disponível: R$ " + String.format("%.2f", getLimiteDisponivel()));
        System.out.println("Tipo: Conta Especial");
        System.out.println("===============================");
    }
}
