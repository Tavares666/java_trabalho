public class ContaPoupanca extends Conta {
    private int diaRendimento;
    
    // Construtor
    public ContaPoupanca(double saldoInicial, int diaRendimento) {
        super(saldoInicial);
        this.diaRendimento = diaRendimento;
    }
    
    // Construtor padrão
    public ContaPoupanca() {
        super();
        this.diaRendimento = 1;
    }
    
    // Getter e Setter
    public int getDiaRendimento() {
        return diaRendimento;
    }
    
    public void setDiaRendimento(int diaRendimento) {
        this.diaRendimento = diaRendimento;
    }
    
    // Método para calcular rendimento
    public void calcularRendimento(double taxaRendimento) {
        if (taxaRendimento > 0) {
            double rendimento = saldo * (taxaRendimento / 100);
            saldo += rendimento;
            System.out.println("Rendimento aplicado! Taxa: " + taxaRendimento + "%");
            System.out.println("Valor do rendimento: R$ " + String.format("%.2f", rendimento));
            System.out.println("Novo saldo: R$ " + String.format("%.2f", saldo));
        } else {
            System.out.println("Taxa de rendimento inválida!");
        }
    }
    
    // Implementação do método abstrato
    @Override
    public String getTipoConta() {
        return "Conta Poupança";
    }
    
    // Sobrescrever método exibirInformacoes para incluir informações específicas
    @Override
    public void exibirInformacoes() {
        System.out.println("=== CONTA POUPANÇA ===");
        System.out.println("Saldo: R$ " + String.format("%.2f", saldo));
        System.out.println("Dia do Rendimento: " + diaRendimento);
        System.out.println("Tributável: Não");
        System.out.println("====================");
    }
}