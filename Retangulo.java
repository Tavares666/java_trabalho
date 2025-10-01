public class Retangulo implements AreaCalculavel {
    private double base;
    private double altura;
    
    // Construtor
    public Retangulo(double base, double altura) {
        this.base = base;
        this.altura = altura;
    }
    
    // Getters e Setters
    public double getBase() {
        return base;
    }
    
    public void setBase(double base) {
        this.base = base;
    }
    
    public double getAltura() {
        return altura;
    }
    
    public void setAltura(double altura) {
        this.altura = altura;
    }
    
    // Implementação do método da interface AreaCalculavel
    @Override
    public double calculaArea() {
        return base * altura;
    }
    
    // Método para exibir informações do retângulo
    public void exibirInformacoes() {
        System.out.println("=== RETÂNGULO ===");
        System.out.println("Base: " + String.format("%.2f", base));
        System.out.println("Altura: " + String.format("%.2f", altura));
        System.out.println("Área: " + String.format("%.2f", calculaArea()));
        System.out.println("================");
    }
}
