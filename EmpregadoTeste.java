public class EmpregadoTeste {
    public static void main(String[] args) {
        System.out.println("=== TESTE DA CLASSE EMPREGADO ===\n");
        
        // Criando dois objetos Empregado
        Empregado empregado1 = new Empregado("João", "Silva", 5000.00);
        Empregado empregado2 = new Empregado("Maria", "Santos", 7500.00);
        
        // Exibindo informações iniciais dos empregados
        System.out.println("INFORMAÇÕES INICIAIS DOS EMPREGADOS:");
        System.out.println("\nEmpregado 1:");
        empregado1.exibirInformacoes();
        
        System.out.println("\nEmpregado 2:");
        empregado2.exibirInformacoes();
        
        // Exibindo apenas os salários anuais iniciais
        System.out.println("\n=== SALÁRIOS ANUAIS INICIAIS ===");
        System.out.println("Salário anual do " + empregado1.getNome() + " " + empregado1.getSobrenome() + 
                          ": R$ " + String.format("%.2f", empregado1.getSalarioAnual()));
        System.out.println("Salário anual do " + empregado2.getNome() + " " + empregado2.getSobrenome() + 
                          ": R$ " + String.format("%.2f", empregado2.getSalarioAnual()));
        
        // Aplicando aumento de 10% para cada empregado
        System.out.println("\n=== APLICANDO AUMENTO DE 10% ===");
        empregado1.darAumento();
        empregado2.darAumento();
        
        System.out.println("Aumento de 10% aplicado para ambos os empregados!");
        
        // Exibindo informações após o aumento
        System.out.println("\nINFORMAÇÕES APÓS O AUMENTO:");
        System.out.println("\nEmpregado 1:");
        empregado1.exibirInformacoes();
        
        System.out.println("\nEmpregado 2:");
        empregado2.exibirInformacoes();
        
        // Exibindo apenas os salários anuais após o aumento
        System.out.println("\n=== SALÁRIOS ANUAIS APÓS O AUMENTO ===");
        System.out.println("Salário anual do " + empregado1.getNome() + " " + empregado1.getSobrenome() + 
                          ": R$ " + String.format("%.2f", empregado1.getSalarioAnual()));
        System.out.println("Salário anual do " + empregado2.getNome() + " " + empregado2.getSobrenome() + 
                          ": R$ " + String.format("%.2f", empregado2.getSalarioAnual()));
        
        // Demonstração adicional: Comparação dos valores
        System.out.println("\n=== COMPARAÇÃO DOS VALORES ===");
        double diferenca1 = empregado1.getSalarioAnual() - (5000.00 * 12);
        double diferenca2 = empregado2.getSalarioAnual() - (7500.00 * 12);
        
        System.out.println("Aumento no salário anual do " + empregado1.getNome() + ": R$ " + 
                          String.format("%.2f", diferenca1));
        System.out.println("Aumento no salário anual do " + empregado2.getNome() + ": R$ " + 
                          String.format("%.2f", diferenca2));
        
        // Teste adicional: Demonstração de validação de salário negativo
        System.out.println("\n=== TESTE ADICIONAL: VALIDAÇÃO DE SALÁRIO NEGATIVO ===");
        Empregado empregado3 = new Empregado("Pedro", "Costa", -2000.00);
        System.out.println("Tentativa de criar empregado com salário negativo:");
        empregado3.exibirInformacoes();
        
        // Teste adicional: Aumento personalizado
        System.out.println("\n=== TESTE ADICIONAL: AUMENTO PERSONALIZADO ===");
        Empregado empregado4 = new Empregado("Ana", "Lima", 3000.00);
        System.out.println("Salário inicial:");
        empregado4.exibirInformacoes();
        
        System.out.println("\nAplicando aumento de 15%:");
        empregado4.darAumento(15.0);
        empregado4.exibirInformacoes();
        
        System.out.println("\n=== FIM DOS TESTES ===");
    }
}
