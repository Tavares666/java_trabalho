public class Main {
    public static void main(String[] args) {
        System.out.println("=== DEMONSTRAÇÃO DAS CLASSES CRIADAS ===\n");
        
        // 1. Demonstração da classe Pessoa
        System.out.println("1. CLASSE PESSOA:");
        Pessoa pessoa1 = new Pessoa("João Silva", 30, "Engenheiro");
        pessoa1.exibirInformacoes();
        System.out.println();
        
        // 2. Demonstração da classe Círculo
        System.out.println("2. CLASSE CÍRCULO:");
        Circulo circulo1 = new Circulo(5.0);
        circulo1.exibirInformacoes();
        System.out.println();
        
        // 3. Demonstração da classe ContaBancária
        System.out.println("3. CLASSE CONTA BANCÁRIA:");
        ContaBancaria conta1 = new ContaBancaria("12345-6", "Maria Santos", 1000.0);
        conta1.exibirInformacoes();
        conta1.depositar(500.0);
        conta1.sacar(200.0);
        conta1.exibirInformacoes();
        System.out.println();
        
        // 4. Demonstração da classe Triângulo
        System.out.println("4. CLASSE TRIÂNGULO:");
        Triangulo triangulo1 = new Triangulo(3, 4, 5);
        triangulo1.exibirInformacoes();
        System.out.println();
        
        Triangulo triangulo2 = new Triangulo(1, 2, 5); // Triângulo inválido
        triangulo2.exibirInformacoes();
        System.out.println();
        
        // 5. Demonstração da classe Calculadora
        System.out.println("5. CLASSE CALCULADORA:");
        Calculadora calc = new Calculadora();
        calc.adicionarNumeros(10, 5, 3, 2);
        calc.exibirTodasOperacoes();
        System.out.println();
        
        // 6. Demonstração das classes PessoaMotorista e Carro (baseadas no UML)
        System.out.println("6. CLASSES PESSOA MOTORISTA E CARRO (UML):");
        Carro carro1 = new Carro("ABC-1234");
        PessoaMotorista motorista1 = new PessoaMotorista("Carlos", carro1);
        
        motorista1.exibirInformacoes();
        System.out.println();
        
        // Simulação de dirigir
        System.out.println("Simulando dirigir:");
        motorista1.ligarCarro();
        motorista1.trocarMacha(2);
        motorista1.acelerar();
        motorista1.frear();
        motorista1.trocarMacha(3);
        motorista1.acelerar();
        motorista1.desligarCarro();
        
        System.out.println("\n=== FIM DA DEMONSTRAÇÃO ===");
    }
}
