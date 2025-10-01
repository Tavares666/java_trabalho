public class SeguroDeVida implements Tributavel {
    private String nomeBeneficiario;
    private double valorSegurado;
    private static final double TAXA_FIXA = 42.00;
    
    // Construtor
    public SeguroDeVida(String nomeBeneficiario, double valorSegurado) {
        this.nomeBeneficiario = nomeBeneficiario;
        this.valorSegurado = valorSegurado;
    }
    
    // Construtor padrão
    public SeguroDeVida() {
        this.nomeBeneficiario = "Não informado";
        this.valorSegurado = 0.0;
    }
    
    // Getters e Setters
    public String getNomeBeneficiario() {
        return nomeBeneficiario;
    }
    
    public void setNomeBeneficiario(String nomeBeneficiario) {
        this.nomeBeneficiario = nomeBeneficiario;
    }
    
    public double getValorSegurado() {
        return valorSegurado;
    }
    
    public void setValorSegurado(double valorSegurado) {
        this.valorSegurado = valorSegurado;
    }
    
    // Implementação do método da interface Tributavel
    @Override
    public double calculaTributos() {
        // Seguro de Vida tem taxa fixa de R$ 42,00
        return TAXA_FIXA;
    }
    
    // Método para exibir informações do seguro
    public void exibirInformacoes() {
        System.out.println("=== SEGURO DE VIDA ===");
        System.out.println("Beneficiário: " + nomeBeneficiario);
        System.out.println("Valor Segurado: R$ " + String.format("%.2f", valorSegurado));
        System.out.println("Tributável: Sim (Taxa fixa)");
        System.out.println("Tributos: R$ " + String.format("%.2f", calculaTributos()));
        System.out.println("=====================");
    }
    
    // Método para obter o tipo do produto
    public String getTipoProduto() {
        return "Seguro de Vida";
    }
}
