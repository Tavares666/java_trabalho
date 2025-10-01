public class PessoaJuridica extends Contribuinte {
    private double rendaBruta;
    
    // Construtor
    public PessoaJuridica(String nome, double rendaBruta) {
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
        // Pessoa Jurídica paga 10% da renda bruta
        return rendaBruta * 0.10;
    }
    
    // Implementação do método abstrato para obter tipo de contribuinte
    @Override
    public String getTipoContribuinte() {
        return "Pessoa Jurídica";
    }
    
    // Sobrescrever método exibirInformacoes para incluir informações específicas
    @Override
    public void exibirInformacoes() {
        System.out.println("=== PESSOA JURÍDICA ===");
        System.out.println("Nome: " + nome);
        System.out.println("Renda Bruta: R$ " + String.format("%.2f", rendaBruta));
        System.out.println("Alíquota: 10%");
        System.out.println("Imposto a pagar: R$ " + String.format("%.2f", calcularImposto()));
        System.out.println("======================");
    }
}
