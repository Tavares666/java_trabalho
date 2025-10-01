public class Circulo implements AreaCalculavel {
    private double raio;
    
    // Construtor
    public Circulo(double raio) {
        this.raio = raio;
    }
    
    // Getter e Setter
    public double getRaio() {
        return raio;
    }
    
    public void setRaio(double raio) {
        this.raio = raio;
    }
    
    // Implementação do método da interface AreaCalculavel
    @Override
    public double calculaArea() {
        return Math.PI * raio * raio;
    }
    
    // Método para calcular o perímetro (circunferência)
    public double calculaPerimetro() {
        return 2 * Math.PI * raio;
    }
    
    // Método para exibir informações do círculo
    public void exibirInformacoes() {
        System.out.println("=== CÍRCULO ===");
        System.out.println("Raio: " + String.format("%.2f", raio));
        System.out.println("Área: " + String.format("%.2f", calculaArea()));
        System.out.println("Perímetro: " + String.format("%.2f", calculaPerimetro()));
        System.out.println("==============");
    }
}