public class TesteAreaCalculavel {
    public static void main(String[] args) {
        System.out.println("=== TESTE DE INTERFACES - ÁREA CALCULÁVEL ===\n");
        
        // Criar objetos das classes que implementam AreaCalculavel
        Quadrado quadrado = new Quadrado(5.0);
        Retangulo retangulo = new Retangulo(4.0, 6.0);
        Circulo circulo = new Circulo(3.0);
        
        // Exibir informações individuais
        System.out.println("1. INFORMAÇÕES INDIVIDUAIS:");
        System.out.println("===========================");
        quadrado.exibirInformacoes();
        System.out.println();
        retangulo.exibirInformacoes();
        System.out.println();
        circulo.exibirInformacoes();
        System.out.println();
        
        // Demonstrar uso da interface através de polimorfismo
        System.out.println("2. USO DA INTERFACE ATRAVÉS DE POLIMORFISMO:");
        System.out.println("=============================================");
        
        // Array de objetos que implementam AreaCalculavel
        AreaCalculavel[] formas = {quadrado, retangulo, circulo};
        
        // Calcular e exibir áreas usando polimorfismo
        for (int i = 0; i < formas.length; i++) {
            System.out.println("Forma " + (i + 1) + ":");
            System.out.println("Área calculada: " + String.format("%.2f", formas[i].calculaArea()));
            System.out.println("Tipo: " + formas[i].getClass().getSimpleName());
            System.out.println();
        }
        
        // Calcular área total
        System.out.println("3. CÁLCULO DE ÁREA TOTAL:");
        System.out.println("========================");
        double areaTotal = 0.0;
        
        for (AreaCalculavel forma : formas) {
            areaTotal += forma.calculaArea();
        }
        
        System.out.println("Área total de todas as formas: " + String.format("%.2f", areaTotal));
        System.out.println();
        
        // Demonstrar diferentes formas geométricas
        System.out.println("4. DIFERENTES FORMAS GEOMÉTRICAS:");
        System.out.println("=================================");
        
        // Criar mais objetos para demonstrar variedade
        Quadrado quadrado2 = new Quadrado(7.5);
        Retangulo retangulo2 = new Retangulo(8.0, 3.5);
        Circulo circulo2 = new Circulo(4.2);
        
        AreaCalculavel[] maisFormas = {quadrado2, retangulo2, circulo2};
        
        for (int i = 0; i < maisFormas.length; i++) {
            System.out.println("Forma " + (i + 1) + ":");
            if (maisFormas[i] instanceof Quadrado) {
                Quadrado q = (Quadrado) maisFormas[i];
                q.exibirInformacoes();
            } else if (maisFormas[i] instanceof Retangulo) {
                Retangulo r = (Retangulo) maisFormas[i];
                r.exibirInformacoes();
            } else if (maisFormas[i] instanceof Circulo) {
                Circulo c = (Circulo) maisFormas[i];
                c.exibirInformacoes();
            }
            System.out.println();
        }
        
        // Demonstrar método estático para calcular área de qualquer forma
        System.out.println("5. MÉTODO UTILITÁRIO:");
        System.out.println("====================");
        System.out.println("Área do quadrado (lado 5): " + String.format("%.2f", calcularArea(quadrado)));
        System.out.println("Área do retângulo (4x6): " + String.format("%.2f", calcularArea(retangulo)));
        System.out.println("Área do círculo (raio 3): " + String.format("%.2f", calcularArea(circulo)));
        System.out.println();
        
        // Demonstrar modificação de valores
        System.out.println("6. MODIFICAÇÃO DE VALORES:");
        System.out.println("=========================");
        System.out.println("Modificando o lado do quadrado de 5.0 para 8.0:");
        quadrado.setLado(8.0);
        System.out.println("Nova área: " + String.format("%.2f", quadrado.calculaArea()));
        System.out.println();
        
        System.out.println("Modificando a base do retângulo de 4.0 para 6.0:");
        retangulo.setBase(6.0);
        System.out.println("Nova área: " + String.format("%.2f", retangulo.calculaArea()));
        System.out.println();
        
        System.out.println("Modificando o raio do círculo de 3.0 para 5.0:");
        circulo.setRaio(5.0);
        System.out.println("Nova área: " + String.format("%.2f", circulo.calculaArea()));
        System.out.println();
        
        System.out.println("=== FIM DOS TESTES ===");
    }
    
    // Método utilitário que aceita qualquer objeto que implementa AreaCalculavel
    public static double calcularArea(AreaCalculavel forma) {
        return forma.calculaArea();
    }
}
