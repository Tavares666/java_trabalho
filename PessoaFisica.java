public class PessoaFisica extends Contribuinte {
    private double rendaBruta;
    
    // Construtor
    public PessoaFisica(String nome, double rendaBruta) {
        super(nome);
        this.rendaBruta = rendaBruta;
    }
    
    // Getter e Setter
    public double getRendaBruta() {
        return rendaBruta;
    }
    
    public void setRendaBruta(double rendaBruta) {
        this.rendaBruta = rendaBruta;
    }
    
    // Implementação do método abstrato para calcular imposto
    @Override
    public double calcularImposto() {
        double imposto = 0.0;
        
        if (rendaBruta <= 1400.00) {
            // Faixa 1: 0 a 1400 - 0% de alíquota
            imposto = 0.0;
        } else if (rendaBruta <= 2100.00) {
            // Faixa 2: 1400,01 a 2100 - 10% de alíquota, parcela a deduzir R$ 100
            imposto = (rendaBruta * 0.10) - 100.00;
        } else if (rendaBruta <= 2800.00) {
            // Faixa 3: 2100,01 a 2800 - 15% de alíquota, parcela a deduzir R$ 270
            imposto = (rendaBruta * 0.15) - 270.00;
        } else if (rendaBruta <= 3600.00) {
            // Faixa 4: 2800,01 a 3600 - 25% de alíquota, parcela a deduzir R$ 500
            imposto = (rendaBruta * 0.25) - 500.00;
        } else {
            // Faixa 5: 3600,01 ou mais - 30% de alíquota, parcela a deduzir R$ 700
            imposto = (rendaBruta * 0.30) - 700.00;
        }
        
        // O imposto não pode ser negativo
        return Math.max(imposto, 0.0);
    }
    
    // Implementação do método abstrato para obter tipo de contribuinte
    @Override
    public String getTipoContribuinte() {
        return "Pessoa Física";
    }
    
    // Método para obter a faixa de renda
    public String getFaixaRenda() {
        if (rendaBruta <= 1400.00) {
            return "0 a 1400 (Isento)";
        } else if (rendaBruta <= 2100.00) {
            return "1400,01 a 2100 (10%)";
        } else if (rendaBruta <= 2800.00) {
            return "2100,01 a 2800 (15%)";
        } else if (rendaBruta <= 3600.00) {
            return "2800,01 a 3600 (25%)";
        } else {
            return "3600,01 ou mais (30%)";
        }
    }
    
    // Sobrescrever método exibirInformacoes para incluir informações específicas
    @Override
    public void exibirInformacoes() {
        System.out.println("=== PESSOA FÍSICA ===");
        System.out.println("Nome: " + nome);
        System.out.println("Renda Bruta: R$ " + String.format("%.2f", rendaBruta));
        System.out.println("Faixa: " + getFaixaRenda());
        System.out.println("Imposto a pagar: R$ " + String.format("%.2f", calcularImposto()));
        System.out.println("====================");
    }
}
