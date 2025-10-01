public class Fatura {
    private String numero;
    private String descricao;
    private int quantidade;
    private double precoPorItem;
    
    // Construtor
    public Fatura(String numero, String descricao, int quantidade, double precoPorItem) {
        this.numero = numero;
        this.descricao = descricao;
        this.quantidade = quantidade;
        this.precoPorItem = precoPorItem;
    }
    
    // Getters e Setters
    public String getNumero() {
        return numero;
    }
    
    public void setNumero(String numero) {
        this.numero = numero;
    }
    
    public String getDescricao() {
        return descricao;
    }
    
    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }
    
    public int getQuantidade() {
        return quantidade;
    }
    
    public void setQuantidade(int quantidade) {
        this.quantidade = quantidade;
    }
    
    public double getPrecoPorItem() {
        return precoPorItem;
    }
    
    public void setPrecoPorItem(double precoPorItem) {
        this.precoPorItem = precoPorItem;
    }
    
    // Método para calcular o total da fatura
    public double getTotalFatura() {
        // Se a quantidade não for positiva, configura como 0
        int qtd = (quantidade > 0) ? quantidade : 0;
        
        // Se o preço por item não for positivo, configura como 0.0
        double preco = (precoPorItem > 0) ? precoPorItem : 0.0;
        
        // Calcula o total
        double total = qtd * preco;
        
        // Se o total não for positivo, retorna 0
        return (total > 0) ? total : 0.0;
    }
    
    // Método para exibir informações da fatura
    public void exibirFatura() {
        System.out.println("=== FATURA ===");
        System.out.println("Número: " + numero);
        System.out.println("Descrição: " + descricao);
        System.out.println("Quantidade: " + quantidade);
        System.out.println("Preço por item: R$ " + String.format("%.2f", precoPorItem));
        System.out.println("Total: R$ " + String.format("%.2f", getTotalFatura()));
        System.out.println("=============");
    }
}
