public class FaturaTeste {
    public static void main(String[] args) {
        System.out.println("=== TESTE DA CLASSE FATURA ===\n");
        
        // Teste 1: Fatura normal com valores positivos
        System.out.println("TESTE 1 - Fatura com valores normais:");
        Fatura fatura1 = new Fatura("FAT-001", "Mouse óptico sem fio", 5, 25.90);
        fatura1.exibirFatura();
        System.out.println();
        
        // Teste 2: Fatura com quantidade zero
        System.out.println("TESTE 2 - Fatura com quantidade zero:");
        Fatura fatura2 = new Fatura("FAT-002", "Teclado mecânico", 0, 150.00);
        fatura2.exibirFatura();
        System.out.println();
        
        // Teste 3: Fatura com preço zero
        System.out.println("TESTE 3 - Fatura com preço zero:");
        Fatura fatura3 = new Fatura("FAT-003", "Cabo USB", 10, 0.0);
        fatura3.exibirFatura();
        System.out.println();
        
        // Teste 4: Fatura com quantidade negativa
        System.out.println("TESTE 4 - Fatura com quantidade negativa:");
        Fatura fatura4 = new Fatura("FAT-004", "Monitor LED", -2, 800.00);
        fatura4.exibirFatura();
        System.out.println();
        
        // Teste 5: Fatura com preço negativo
        System.out.println("TESTE 5 - Fatura com preço negativo:");
        Fatura fatura5 = new Fatura("FAT-005", "Headset gamer", 3, -50.00);
        fatura5.exibirFatura();
        System.out.println();
        
        // Teste 6: Fatura com ambos valores negativos
        System.out.println("TESTE 6 - Fatura com quantidade e preço negativos:");
        Fatura fatura6 = new Fatura("FAT-006", "Webcam HD", -1, -200.00);
        fatura6.exibirFatura();
        System.out.println();
        
        // Teste 7: Demonstração de modificação de valores usando setters
        System.out.println("TESTE 7 - Modificação de valores usando setters:");
        Fatura fatura7 = new Fatura("FAT-007", "Placa de vídeo", 1, 1200.00);
        System.out.println("Fatura original:");
        fatura7.exibirFatura();
        
        System.out.println("\nModificando quantidade para 2:");
        fatura7.setQuantidade(2);
        fatura7.exibirFatura();
        
        System.out.println("\nModificando preço para 1000.00:");
        fatura7.setPrecoPorItem(1000.00);
        fatura7.exibirFatura();
        System.out.println();
        
        // Teste 8: Teste com valores decimais
        System.out.println("TESTE 8 - Fatura com valores decimais:");
        Fatura fatura8 = new Fatura("FAT-008", "Memória RAM 8GB", 3, 89.99);
        fatura8.exibirFatura();
        System.out.println();
        
        // Teste 9: Demonstração de getters
        System.out.println("TESTE 9 - Demonstração dos getters:");
        Fatura fatura9 = new Fatura("FAT-009", "SSD 500GB", 2, 299.50);
        System.out.println("Número: " + fatura9.getNumero());
        System.out.println("Descrição: " + fatura9.getDescricao());
        System.out.println("Quantidade: " + fatura9.getQuantidade());
        System.out.println("Preço por item: R$ " + String.format("%.2f", fatura9.getPrecoPorItem()));
        System.out.println("Total calculado: R$ " + String.format("%.2f", fatura9.getTotalFatura()));
        System.out.println();
        
        // Teste 10: Resumo dos testes
        System.out.println("TESTE 10 - Resumo dos totais calculados:");
        System.out.println("Fatura 1 (normal): R$ " + String.format("%.2f", fatura1.getTotalFatura()));
        System.out.println("Fatura 2 (qtd=0): R$ " + String.format("%.2f", fatura2.getTotalFatura()));
        System.out.println("Fatura 3 (preço=0): R$ " + String.format("%.2f", fatura3.getTotalFatura()));
        System.out.println("Fatura 4 (qtd negativa): R$ " + String.format("%.2f", fatura4.getTotalFatura()));
        System.out.println("Fatura 5 (preço negativo): R$ " + String.format("%.2f", fatura5.getTotalFatura()));
        System.out.println("Fatura 6 (ambos negativos): R$ " + String.format("%.2f", fatura6.getTotalFatura()));
        System.out.println("Fatura 7 (modificada): R$ " + String.format("%.2f", fatura7.getTotalFatura()));
        System.out.println("Fatura 8 (decimais): R$ " + String.format("%.2f", fatura8.getTotalFatura()));
        System.out.println("Fatura 9 (getters): R$ " + String.format("%.2f", fatura9.getTotalFatura()));
        
        System.out.println("\n=== FIM DOS TESTES ===");
    }
}
