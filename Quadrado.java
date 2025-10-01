public class Quadrado implements AreaCalculavel {
    private double lado;
    
    // Construtor
    public Quadrado(double lado) {
        this.lado = lado;
    }
    
    // Getter e Setter
    public double getLado() {
        return lado;
    }
    
    public void setLado(double lado) {
        this.lado = lado;
    }
    
    // Implementação do método da interface AreaCalculavel
    @Override
    public double calculaArea() {
        return lado * lado;
    }
    
    // Método para exibir informações do quadrado
    public void exibirInformacoes() {
        System.out.println("=== QUADRADO ===");
        System.out.println("Lado: " + String.format("%.2f", lado));
        System.out.println("Área: " + String.format("%.2f", calculaArea()));
        System.out.println("===============");
    }
}
