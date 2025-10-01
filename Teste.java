public class Teste {
    public static void main(String[] args) {
        System.out.println("=== TESTE DAS CLASSES DE CONTA BANCÁRIA ===\n");
        
        // Criar contas
        System.out.println("1. CRIANDO CONTAS:");
        System.out.println("==================");
        
        // Criar conta bancária comum
        ContaBancaria contaComum = new ContaBancaria("João Silva", "12345-6", 1000.00);
        System.out.println("Conta bancária comum criada:");
        contaComum.exibirDadosConta();
        System.out.println();
        
        // Criar conta poupança
        ContaPoupanca contaPoupanca = new ContaPoupanca("Maria Santos", "67890-1", 2000.00, 5);
        System.out.println("Conta poupança criada:");
        contaPoupanca.exibirDadosConta();
        System.out.println();
        
        // Criar conta especial
        ContaEspecial contaEspecial = new ContaEspecial("Pedro Costa", "11111-2", 1500.00, 500.00);
        System.out.println("Conta especial criada:");
        contaEspecial.exibirDadosConta();
        System.out.println();
        
        // Sacar um valor das contas
        System.out.println("2. REALIZANDO SAQUES:");
        System.out.println("====================");
        
        System.out.println("Tentando sacar R$ 500,00 da conta comum:");
        contaComum.sacar(500.00);
        contaComum.exibirDadosConta();
        System.out.println();
        
        System.out.println("Tentando sacar R$ 800,00 da conta poupança:");
        contaPoupanca.sacar(800.00);
        contaPoupanca.exibirDadosConta();
        System.out.println();
        
        System.out.println("Tentando sacar R$ 1000,00 da conta especial (dentro do limite):");
        contaEspecial.sacar(1000.00);
        contaEspecial.exibirDadosConta();
        System.out.println();
        
        System.out.println("Tentando sacar R$ 1200,00 da conta especial (fora do limite):");
        contaEspecial.sacar(1200.00);
        contaEspecial.exibirDadosConta();
        System.out.println();
        
        // Depositar
        System.out.println("3. REALIZANDO DEPÓSITOS:");
        System.out.println("=======================");
        
        System.out.println("Depositando R$ 300,00 na conta comum:");
        contaComum.depositar(300.00);
        contaComum.exibirDadosConta();
        System.out.println();
        
        System.out.println("Depositando R$ 500,00 na conta poupança:");
        contaPoupanca.depositar(500.00);
        contaPoupanca.exibirDadosConta();
        System.out.println();
        
        System.out.println("Depositando R$ 200,00 na conta especial:");
        contaEspecial.depositar(200.00);
        contaEspecial.exibirDadosConta();
        System.out.println();
        
        // Mostrar novo saldo a partir de um rendimento (apenas para conta poupança)
        System.out.println("4. APLICANDO RENDIMENTO NA CONTA POUPANÇA:");
        System.out.println("==========================================");
        
        System.out.println("Saldo antes do rendimento:");
        contaPoupanca.exibirDadosConta();
        System.out.println();
        
        System.out.println("Aplicando rendimento de 0.5%:");
        contaPoupanca.calcularNovoSaldo(0.5);
        System.out.println();
        
        System.out.println("Saldo após o rendimento:");
        contaPoupanca.exibirDadosConta();
        System.out.println();
        
        // Mostrar só dados da conta do cliente
        System.out.println("5. DADOS FINAIS DAS CONTAS:");
        System.out.println("===========================");
        
        System.out.println("Dados da conta comum:");
        contaComum.exibirDadosConta();
        System.out.println();
        
        System.out.println("Dados da conta poupança:");
        contaPoupanca.exibirDadosConta();
        System.out.println();
        
        System.out.println("Dados da conta especial:");
        contaEspecial.exibirDadosConta();
        System.out.println();
        
        // Teste adicional: Demonstração de herança e polimorfismo
        System.out.println("6. TESTE ADICIONAL - POLIMORFISMO:");
        System.out.println("=================================");
        
        // Array de contas para demonstrar polimorfismo
        ContaBancaria[] contas = {contaComum, contaPoupanca, contaEspecial};
        
        System.out.println("Listando todas as contas usando polimorfismo:");
        for (int i = 0; i < contas.length; i++) {
            System.out.println("Conta " + (i + 1) + ":");
            contas[i].exibirDadosConta();
            System.out.println();
        }
        
        // Teste de saque usando polimorfismo
        System.out.println("Testando saques usando polimorfismo:");
        for (int i = 0; i < contas.length; i++) {
            System.out.println("Tentando sacar R$ 100,00 da conta " + (i + 1) + ":");
            contas[i].sacar(100.00);
            System.out.println();
        }
        
        System.out.println("=== FIM DOS TESTES ===");
    }
}
