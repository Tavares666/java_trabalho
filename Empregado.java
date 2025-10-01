public class Empregado {
    private String nome;
    private String sobrenome;
    private double salarioMensal;
    
    // Construtor
    public Empregado(String nome, String sobrenome, double salarioMensal) {
        this.nome = nome;
        this.sobrenome = sobrenome;
        // Se o salário mensal não for positivo, configura como 0.0
        this.salarioMensal = (salarioMensal > 0) ? salarioMensal : 0.0;
    }
    
    // Getters e Setters
    public String getNome() {
        return nome;
    }
    
    public void setNome(String nome) {
        this.nome = nome;
    }
    
    public String getSobrenome() {
        return sobrenome;
    }
    
    public void setSobrenome(String sobrenome) {
        this.sobrenome = sobrenome;
    }
    
    public double getSalarioMensal() {
        return salarioMensal;
    }
    
    public void setSalarioMensal(double salarioMensal) {
        // Se o salário mensal não for positivo, configura como 0.0
        this.salarioMensal = (salarioMensal > 0) ? salarioMensal : 0.0;
    }
    
    // Método para calcular o salário anual
    public double getSalarioAnual() {
        return salarioMensal * 12;
    }
    
    // Método para dar aumento de 10%
    public void darAumento() {
        salarioMensal *= 1.10; // Aumento de 10%
    }
    
    // Método para dar aumento com percentual personalizado
    public void darAumento(double percentual) {
        if (percentual > 0) {
            salarioMensal *= (1 + percentual / 100);
        }
    }
    
    // Método para exibir informações do empregado
    public void exibirInformacoes() {
        System.out.println("=== INFORMAÇÕES DO EMPREGADO ===");
        System.out.println("Nome: " + nome);
        System.out.println("Sobrenome: " + sobrenome);
        System.out.println("Salário Mensal: R$ " + String.format("%.2f", salarioMensal));
        System.out.println("Salário Anual: R$ " + String.format("%.2f", getSalarioAnual()));
        System.out.println("===============================");
    }
}
