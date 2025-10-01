import java.util.ArrayList;
import java.util.List;

public class Calculadora {
    private List<Double> numeros;
    
    // Construtor
    public Calculadora() {
        this.numeros = new ArrayList<>();
    }
    
    // Método para adicionar um número à lista
    public void adicionarNumero(double numero) {
        numeros.add(numero);
    }
    
    // Método para adicionar múltiplos números
    public void adicionarNumeros(double... numeros) {
        for (double numero : numeros) {
            this.numeros.add(numero);
        }
    }
    
    // Método para limpar a lista de números
    public void limparNumeros() {
        numeros.clear();
    }
    
    // Método para obter a lista de números
    public List<Double> getNumeros() {
        return new ArrayList<>(numeros);
    }
    
    // Método para realizar soma
    public double somar() {
        if (numeros.isEmpty()) {
            System.out.println("Nenhum número foi adicionado!");
            return 0;
        }
        
        double soma = 0;
        for (double numero : numeros) {
            soma += numero;
        }
        
        System.out.println("Soma: " + formatarResultado(soma));
        return soma;
    }
    
    // Método para realizar subtração
    public double subtrair() {
        if (numeros.isEmpty()) {
            System.out.println("Nenhum número foi adicionado!");
            return 0;
        }
        
        if (numeros.size() == 1) {
            System.out.println("Subtração: " + formatarResultado(numeros.get(0)));
            return numeros.get(0);
        }
        
        double resultado = numeros.get(0);
        for (int i = 1; i < numeros.size(); i++) {
            resultado -= numeros.get(i);
        }
        
        System.out.println("Subtração: " + formatarResultado(resultado));
        return resultado;
    }
    
    // Método para realizar multiplicação
    public double multiplicar() {
        if (numeros.isEmpty()) {
            System.out.println("Nenhum número foi adicionado!");
            return 0;
        }
        
        double produto = 1;
        for (double numero : numeros) {
            produto *= numero;
        }
        
        System.out.println("Multiplicação: " + formatarResultado(produto));
        return produto;
    }
    
    // Método para realizar divisão
    public double dividir() {
        if (numeros.isEmpty()) {
            System.out.println("Nenhum número foi adicionado!");
            return 0;
        }
        
        if (numeros.size() == 1) {
            System.out.println("Divisão: " + formatarResultado(numeros.get(0)));
            return numeros.get(0);
        }
        
        double resultado = numeros.get(0);
        for (int i = 1; i < numeros.size(); i++) {
            if (numeros.get(i) == 0) {
                System.out.println("Erro: Divisão por zero!");
                return Double.NaN;
            }
            resultado /= numeros.get(i);
        }
        
        System.out.println("Divisão: " + formatarResultado(resultado));
        return resultado;
    }
    
    // Método auxiliar para formatar o resultado
    private String formatarResultado(double resultado) {
        if (Double.isNaN(resultado)) {
            return "Indefinido";
        }
        return String.format("%.2f", resultado);
    }
    
    // Método para exibir os números armazenados
    public void exibirNumeros() {
        if (numeros.isEmpty()) {
            System.out.println("Nenhum número foi adicionado!");
            return;
        }
        
        System.out.println("Números armazenados: " + numeros);
    }
    
    // Método para exibir todas as operações
    public void exibirTodasOperacoes() {
        System.out.println("=== Resultados das Operações ===");
        exibirNumeros();
        somar();
        subtrair();
        multiplicar();
        dividir();
        System.out.println("===============================");
    }
}
