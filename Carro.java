public class Carro {
    private String placa;
    private int marcha;
    
    // Construtor
    public Carro(String placa) {
        this.placa = placa;
        this.marcha = 0; // Carro inicia desligado (marcha 0)
    }
    
    // Getters e Setters
    public String getPlaca() {
        return placa;
    }
    
    public void setPlaca(String placa) {
        this.placa = placa;
    }
    
    public int getMarcha() {
        return marcha;
    }
    
    public void setMarcha(int marcha) {
        this.marcha = marcha;
    }
    
    // Método para ligar o carro
    public void ligar() {
        if (marcha == 0) {
            marcha = 1; // Primeira marcha ao ligar
            System.out.println("Carro ligado! Marcha atual: " + marcha);
        } else {
            System.out.println("O carro já está ligado!");
        }
    }
    
    // Método para trocar marcha
    public void trocarMarcha(int novaMarcha) {
        if (marcha == 0) {
            System.out.println("Ligue o carro primeiro!");
            return;
        }
        
        if (novaMarcha >= 0 && novaMarcha <= 5) {
            marcha = novaMarcha;
            if (marcha == 0) {
                System.out.println("Carro desligado. Marcha atual: " + marcha);
            } else {
                System.out.println("Marcha alterada para: " + marcha);
            }
        } else {
            System.out.println("Marcha inválida! Use marchas de 0 a 5.");
        }
    }
    
    // Método para acelerar
    public void acelerar() {
        if (marcha == 0) {
            System.out.println("Ligue o carro primeiro!");
            return;
        }
        
        if (marcha == 1) {
            System.out.println("Acelerando em primeira marcha...");
        } else if (marcha == 2) {
            System.out.println("Acelerando em segunda marcha...");
        } else if (marcha == 3) {
            System.out.println("Acelerando em terceira marcha...");
        } else if (marcha == 4) {
            System.out.println("Acelerando em quarta marcha...");
        } else if (marcha == 5) {
            System.out.println("Acelerando em quinta marcha...");
        }
    }
    
    // Método para frear
    public void frear() {
        if (marcha == 0) {
            System.out.println("O carro está desligado!");
            return;
        }
        
        System.out.println("Freando o carro...");
        if (marcha > 1) {
            marcha--; // Reduz marcha ao frear
            System.out.println("Marcha reduzida para: " + marcha);
        }
    }
    
    // Método para desligar o carro
    public void desligar() {
        if (marcha != 0) {
            marcha = 0;
            System.out.println("Carro desligado!");
        } else {
            System.out.println("O carro já está desligado!");
        }
    }
    
    // Método para exibir informações do carro
    public void exibirInformacoes() {
        System.out.println("=== Informações do Carro ===");
        System.out.println("Placa: " + placa);
        System.out.println("Marcha atual: " + marcha);
        System.out.println("Status: " + (marcha == 0 ? "Desligado" : "Ligado"));
        System.out.println("===========================");
    }
}
