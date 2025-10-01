public class Triangulo {
    private double lado1;
    private double lado2;
    private double lado3;
    
    // Construtor
    public Triangulo(double lado1, double lado2, double lado3) {
        this.lado1 = lado1;
        this.lado2 = lado2;
        this.lado3 = lado3;
    }
    
    // Getters e Setters
    public double getLado1() {
        return lado1;
    }
    
    public void setLado1(double lado1) {
        this.lado1 = lado1;
    }
    
    public double getLado2() {
        return lado2;
    }
    
    public void setLado2(double lado2) {
        this.lado2 = lado2;
    }
    
    public double getLado3() {
        return lado3;
    }
    
    public void setLado3(double lado3) {
        this.lado3 = lado3;
    }
    
    // Método para verificar se é um triângulo válido
    public boolean ehTrianguloValido() {
        return (lado1 + lado2 > lado3) && 
               (lado1 + lado3 > lado2) && 
               (lado2 + lado3 > lado1) &&
               lado1 > 0 && lado2 > 0 && lado3 > 0;
    }
    
    // Método para calcular a área do triângulo usando a fórmula de Heron
    public double calcularArea() {
        if (!ehTrianguloValido()) {
            System.out.println("Não é possível calcular a área de um triângulo inválido!");
            return 0;
        }
        
        double semiPerimetro = calcularPerimetro() / 2;
        return Math.sqrt(semiPerimetro * (semiPerimetro - lado1) * 
                        (semiPerimetro - lado2) * (semiPerimetro - lado3));
    }
    
    // Método para calcular o perímetro do triângulo
    public double calcularPerimetro() {
        if (!ehTrianguloValido()) {
            System.out.println("Não é possível calcular o perímetro de um triângulo inválido!");
            return 0;
        }
        
        return lado1 + lado2 + lado3;
    }
    
    // Método para determinar o tipo do triângulo
    public String tipoTriangulo() {
        if (!ehTrianguloValido()) {
            return "Inválido";
        }
        
        if (lado1 == lado2 && lado2 == lado3) {
            return "Equilátero";
        } else if (lado1 == lado2 || lado2 == lado3 || lado1 == lado3) {
            return "Isósceles";
        } else {
            return "Escaleno";
        }
    }
    
    // Método para exibir informações do triângulo
    public void exibirInformacoes() {
        System.out.println("=== Informações do Triângulo ===");
        System.out.println("Lado 1: " + lado1);
        System.out.println("Lado 2: " + lado2);
        System.out.println("Lado 3: " + lado3);
        System.out.println("É válido: " + (ehTrianguloValido() ? "Sim" : "Não"));
        
        if (ehTrianguloValido()) {
            System.out.println("Tipo: " + tipoTriangulo());
            System.out.println("Perímetro: " + String.format("%.2f", calcularPerimetro()));
            System.out.println("Área: " + String.format("%.2f", calcularArea()));
        }
        
        System.out.println("===============================");
    }
}
