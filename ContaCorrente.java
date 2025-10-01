public class ContaCorrente extends Conta implements Tributavel {
    private double limite;
    
    // Construtor
    public ContaCorrente(double saldoInicial, double limite) {
        super(saldoInicial);
        this.limite = limite;
    }
    
    // Construtor padrão
    public ContaCorrente() {
        super();
        this.limite = 0.0;
    }
    
    // Getter e Setter
    public double getLimite() {
        return limite;
    }
    
    public void setLimite(double limite) {
        this.limite = limite;
    }
    
    // Sobrescrever método sacar para considerar o limite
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
    
    // Implementação do método da interface Tributavel
    @Override
    public double calculaTributos() {
        // Conta Corrente paga 1% do saldo em tributos
        return saldo * 0.01;
    }
    
    // Implementação do método abstrato
    @Override
    public String getTipoConta() {
        return "Conta Corrente";
    }
    
    // Sobrescrever método exibirInformacoes para incluir informações específicas
    @Override
    public void exibirInformacoes() {
        System.out.println("=== CONTA CORRENTE ===");
        System.out.println("Saldo: R$ " + String.format("%.2f", saldo));
        System.out.println("Limite: R$ " + String.format("%.2f", limite));
        System.out.println("Limite Disponível: R$ " + String.format("%.2f", saldo + limite));
        System.out.println("Tributável: Sim (1% do saldo)");
        System.out.println("Tributos: R$ " + String.format("%.2f", calculaTributos()));
        System.out.println("=====================");
    }
}
