public class TestaTributavel {
    public static void main(String[] args) {
        System.out.println("=== SISTEMA DE TRIBUTAÇÃO BANCÁRIA ===\n");
        
        // Criar objetos para teste
        ContaPoupanca poupanca = new ContaPoupanca(5000.00, 5);
        ContaCorrente corrente = new ContaCorrente(3000.00, 1000.00);
        SeguroDeVida seguro = new SeguroDeVida("João Silva", 100000.00);
        
        // Exibir informações iniciais
        System.out.println("1. INFORMAÇÕES INICIAIS DOS PRODUTOS:");
        System.out.println("=====================================");
        poupanca.exibirInformacoes();
        System.out.println();
        corrente.exibirInformacoes();
        System.out.println();
        seguro.exibirInformacoes();
        System.out.println();
        
        // Testar operações bancárias
        System.out.println("2. TESTANDO OPERAÇÕES BANCÁRIAS:");
        System.out.println("================================");
        
        System.out.println("Depositando R$ 1000,00 na poupança:");
        poupanca.depositar(1000.00);
        System.out.println("Saldo atual: R$ " + String.format("%.2f", poupanca.obterSaldo()));
        System.out.println();
        
        System.out.println("Sacando R$ 500,00 da conta corrente:");
        corrente.sacar(500.00);
        System.out.println("Saldo atual: R$ " + String.format("%.2f", corrente.obterSaldo()));
        System.out.println();
        
        // Aplicar rendimento na poupança
        System.out.println("3. APLICANDO RENDIMENTO NA POUPANÇA:");
        System.out.println("===================================");
        poupanca.calcularRendimento(0.5);
        System.out.println();
        
        // Calcular tributos usando polimorfismo
        System.out.println("4. CÁLCULO DE TRIBUTOS (POLIMORFISMO):");
        System.out.println("======================================");
        
        // Array de objetos tributáveis
        Tributavel[] tributaveis = {corrente, seguro};
        
        double totalTributos = 0.0;
        
        for (int i = 0; i < tributaveis.length; i++) {
            double tributo = tributaveis[i].calculaTributos();
            totalTributos += tributo;
            
            System.out.println("Tributável " + (i + 1) + ":");
            System.out.println("Tipo: " + tributaveis[i].getClass().getSimpleName());
            System.out.println("Tributo: R$ " + String.format("%.2f", tributo));
            System.out.println();
        }
        
        System.out.println("Total de tributos arrecadados: R$ " + String.format("%.2f", totalTributos));
        System.out.println();
        
        // Demonstrar que ContaPoupanca não é tributável
        System.out.println("5. VERIFICAÇÃO DE TRIBUTABILIDADE:");
        System.out.println("==================================");
        
        System.out.println("Conta Poupança é tributável? " + (poupanca instanceof Tributavel ? "Sim" : "Não"));
        System.out.println("Conta Corrente é tributável? " + (corrente instanceof Tributavel ? "Sim" : "Não"));
        System.out.println("Seguro de Vida é tributável? " + (seguro instanceof Tributavel ? "Sim" : "Não"));
        System.out.println();
        
        // Testar diferentes cenários de tributação
        System.out.println("6. CENÁRIOS DE TRIBUTAÇÃO:");
        System.out.println("=========================");
        
        // Criar mais contas para demonstrar diferentes valores
        ContaCorrente corrente2 = new ContaCorrente(10000.00, 2000.00);
        SeguroDeVida seguro2 = new SeguroDeVida("Maria Santos", 200000.00);
        
        System.out.println("Conta Corrente com saldo R$ 10.000,00:");
        System.out.println("Tributo (1%): R$ " + String.format("%.2f", corrente2.calculaTributos()));
        System.out.println();
        
        System.out.println("Seguro de Vida para Maria Santos:");
        System.out.println("Tributo (taxa fixa): R$ " + String.format("%.2f", seguro2.calculaTributos()));
        System.out.println();
        
        // Demonstrar uso de método utilitário
        System.out.println("7. MÉTODO UTILITÁRIO DE TRIBUTAÇÃO:");
        System.out.println("===================================");
        
        System.out.println("Tributo da conta corrente: R$ " + String.format("%.2f", calcularTributo(corrente)));
        System.out.println("Tributo do seguro: R$ " + String.format("%.2f", calcularTributo(seguro)));
        System.out.println();
        
        // Resumo final
        System.out.println("8. RESUMO FINAL:");
        System.out.println("===============");
        System.out.println("Produtos não tributáveis: Conta Poupança");
        System.out.println("Produtos tributáveis:");
        System.out.println("- Conta Corrente: 1% do saldo");
        System.out.println("- Seguro de Vida: Taxa fixa de R$ 42,00");
        System.out.println();
        
        System.out.println("=== FIM DO TESTE DE TRIBUTAÇÃO ===");
    }
    
    // Método utilitário para calcular tributo de qualquer objeto tributável
    public static double calcularTributo(Tributavel tributavel) {
        return tributavel.calculaTributos();
    }
}
