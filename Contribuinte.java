public abstract class Contribuinte {
    protected String nome;
    
    // Construtor
    public Contribuinte(String nome) {
        this.nome = nome;
    }
    
    // Getter e Setter
    public String getNome() {
        return nome;
    }
    
    public void setNome(String nome) {
        this.nome = nome;
    }
    
    // Método abstrato para calcular imposto (deve ser implementado pelas subclasses)
    public abstract double calcularImposto();
    
    // Método para exibir informações do contribuinte
    public void exibirInformacoes() {
        System.out.println("Nome: " + nome);
        System.out.println("Tipo: " + getTipoContribuinte());
        System.out.println("Imposto a pagar: R$ " + String.format("%.2f", calcularImposto()));
        System.out.println("------------------------");
    }
    
    // Método abstrato para obter o tipo de contribuinte
    public abstract String getTipoContribuinte();
}
