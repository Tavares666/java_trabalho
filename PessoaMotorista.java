public class PessoaMotorista {
    private String nome;
    private Carro meuCarro;
    
    // Construtor
    public PessoaMotorista(String nome) {
        this.nome = nome;
        this.meuCarro = null;
    }
    
    // Construtor com carro
    public PessoaMotorista(String nome, Carro carro) {
        this.nome = nome;
        this.meuCarro = carro;
    }
    
    // Getters e Setters
    public String getNome() {
        return nome;
    }
    
    public void setNome(String nome) {
        this.nome = nome;
    }
    
    public Carro getMeuCarro() {
        return meuCarro;
    }
    
    public void setMeuCarro(Carro meuCarro) {
        this.meuCarro = meuCarro;
    }
    
    // Método para ligar o carro
    public void ligarCarro() {
        if (meuCarro != null) {
            System.out.println(nome + " está ligando o carro...");
            meuCarro.ligar();
        } else {
            System.out.println(nome + " não possui um carro!");
        }
    }
    
    // Método para trocar marcha (com correção do nome do método)
    public void trocarMacha(int marcha) {
        if (meuCarro != null) {
            System.out.println(nome + " está trocando a marcha...");
            meuCarro.trocarMarcha(marcha);
        } else {
            System.out.println(nome + " não possui um carro!");
        }
    }
    
    // Método para acelerar
    public void acelerar() {
        if (meuCarro != null) {
            System.out.println(nome + " está acelerando...");
            meuCarro.acelerar();
        } else {
            System.out.println(nome + " não possui um carro!");
        }
    }
    
    // Método para frear
    public void frear() {
        if (meuCarro != null) {
            System.out.println(nome + " está freando...");
            meuCarro.frear();
        } else {
            System.out.println(nome + " não possui um carro!");
        }
    }
    
    // Método para desligar o carro
    public void desligarCarro() {
        if (meuCarro != null) {
            System.out.println(nome + " está desligando o carro...");
            meuCarro.desligar();
        } else {
            System.out.println(nome + " não possui um carro!");
        }
    }
    
    // Método para exibir informações da pessoa motorista
    public void exibirInformacoes() {
        System.out.println("=== Informações da Pessoa Motorista ===");
        System.out.println("Nome: " + nome);
        if (meuCarro != null) {
            System.out.println("Possui carro: Sim");
            meuCarro.exibirInformacoes();
        } else {
            System.out.println("Possui carro: Não");
        }
        System.out.println("=====================================");
    }
}
