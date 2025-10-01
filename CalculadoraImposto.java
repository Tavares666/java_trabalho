public class CalculadoraImposto {
    public static void main(String[] args) {
        System.out.println("=== CALCULADORA DE IMPOSTO DE RENDA ===\n");
        
        // Criar array de contribuintes (3 Pessoa Física e 3 Pessoa Jurídica)
        Contribuinte[] contribuintes = new Contribuinte[6];
        
        // Criar 3 Pessoas Físicas com diferentes faixas de renda
        contribuintes[0] = new PessoaFisica("João Silva", 1200.00);        // Isento
        contribuintes[1] = new PessoaFisica("Maria Santos", 1800.00);      // 10%
        contribuintes[2] = new PessoaFisica("Pedro Costa", 2500.00);       // 15%
        
        // Criar 3 Pessoas Jurídicas
        contribuintes[3] = new PessoaJuridica("Empresa ABC Ltda", 50000.00);
        contribuintes[4] = new PessoaJuridica("Comércio XYZ S.A.", 75000.00);
        contribuintes[5] = new PessoaJuridica("Indústria 123 ME", 120000.00);
        
        // Exibir informações de todos os contribuintes
        System.out.println("INFORMAÇÕES DOS CONTRIBUINTES:");
        System.out.println("===============================");
        
        for (int i = 0; i < contribuintes.length; i++) {
            System.out.println("Contribuinte " + (i + 1) + ":");
            contribuintes[i].exibirInformacoes();
            System.out.println();
        }
        
        // Calcular total de impostos arrecadados
        System.out.println("RESUMO DOS IMPOSTOS:");
        System.out.println("===================");
        
        double totalImpostos = 0.0;
        double totalPF = 0.0;
        double totalPJ = 0.0;
        int contadorPF = 0;
        int contadorPJ = 0;
        
        for (Contribuinte contribuinte : contribuintes) {
            double imposto = contribuinte.calcularImposto();
            totalImpostos += imposto;
            
            if (contribuinte instanceof PessoaFisica) {
                totalPF += imposto;
                contadorPF++;
            } else if (contribuinte instanceof PessoaJuridica) {
                totalPJ += imposto;
                contadorPJ++;
            }
        }
        
        System.out.println("Total de impostos arrecadados: R$ " + String.format("%.2f", totalImpostos));
        System.out.println("Impostos de Pessoa Física (" + contadorPF + " contribuintes): R$ " + String.format("%.2f", totalPF));
        System.out.println("Impostos de Pessoa Jurídica (" + contadorPJ + " contribuintes): R$ " + String.format("%.2f", totalPJ));
        System.out.println();
        
        // Exibir tabela de faixas para Pessoa Física
        System.out.println("TABELA DE FAIXAS DE IMPOSTO - PESSOA FÍSICA:");
        System.out.println("===========================================");
        System.out.println("Renda Bruta          | Alíquota | Parcela a Deduzir");
        System.out.println("---------------------|----------|------------------");
        System.out.println("0 a 1400            | 0%       | R$ 0");
        System.out.println("1400,01 a 2100      | 10%      | R$ 100");
        System.out.println("2100,01 a 2800      | 15%      | R$ 270");
        System.out.println("2800,01 a 3600      | 25%      | R$ 500");
        System.out.println("3600,01 ou mais     | 30%      | R$ 700");
        System.out.println();
        
        // Exibir regra para Pessoa Jurídica
        System.out.println("REGRA DE IMPOSTO - PESSOA JURÍDICA:");
        System.out.println("===================================");
        System.out.println("Alíquota: 10% da renda bruta");
        System.out.println("Fórmula: Imposto = Renda Bruta × 0,10");
        System.out.println();
        
        // Demonstração de cálculo detalhado para uma Pessoa Física
        System.out.println("DEMONSTRAÇÃO DE CÁLCULO DETALHADO:");
        System.out.println("==================================");
        PessoaFisica exemplo = new PessoaFisica("Exemplo", 2500.00);
        System.out.println("Contribuinte: " + exemplo.getNome());
        System.out.println("Renda Bruta: R$ " + String.format("%.2f", exemplo.getRendaBruta()));
        System.out.println("Faixa: " + exemplo.getFaixaRenda());
        System.out.println("Cálculo: R$ " + String.format("%.2f", exemplo.getRendaBruta()) + " × 15% - R$ 270,00");
        System.out.println("Imposto: R$ " + String.format("%.2f", exemplo.calcularImposto()));
        System.out.println();
        
        // Demonstração de cálculo para Pessoa Jurídica
        System.out.println("DEMONSTRAÇÃO DE CÁLCULO - PESSOA JURÍDICA:");
        System.out.println("==========================================");
        PessoaJuridica exemploPJ = new PessoaJuridica("Exemplo PJ", 100000.00);
        System.out.println("Contribuinte: " + exemploPJ.getNome());
        System.out.println("Renda Bruta: R$ " + String.format("%.2f", exemploPJ.getRendaBruta()));
        System.out.println("Cálculo: R$ " + String.format("%.2f", exemploPJ.getRendaBruta()) + " × 10%");
        System.out.println("Imposto: R$ " + String.format("%.2f", exemploPJ.calcularImposto()));
        System.out.println();
        
        System.out.println("=== FIM DO CÁLCULO DE IMPOSTOS ===");
    }
}
