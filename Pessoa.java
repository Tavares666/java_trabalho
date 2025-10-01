public class Pessoa {
    private String nome;
    private int idade;
    private String profissao;
    
    // Construtor
    public Pessoa(String nome, int idade, String profissao) {
        this.nome = nome;
        this.idade = idade;
        this.profissao = profissao;
    }
    
    // Getters e Setters
    public String getNome() {
        return nome;
    }
    
    public void setNome(String nome) {
        this.nome = nome;
    }
    
    public int getIdade() {
        return idade;
    }
    
    public void setIdade(int idade) {
        this.idade = idade;
    }
    
    public String getProfissao() {
        return profissao;
    }
    
    public void setProfissao(String profissao) {
        this.profissao = profissao;
    }
    
    // Método para calcular idade em anos bissextos
    public int calcularIdadeEmAnosBissextos() {
        int anosBissextos = 0;
        int anoAtual = 2024; // Assumindo ano atual como 2024
        int anoNascimento = anoAtual - idade;
        
        for (int ano = anoNascimento; ano <= anoAtual; ano++) {
            if (ehAnoBissexto(ano)) {
                anosBissextos++;
            }
        }
        
        return anosBissextos;
    }
    
    // Método auxiliar para verificar se um ano é bissexto
    private boolean ehAnoBissexto(int ano) {
        return (ano % 4 == 0 && ano % 100 != 0) || (ano % 400 == 0);
    }
    
    // Método para exibir informações da pessoa
    public void exibirInformacoes() {
        System.out.println("=== Informações da Pessoa ===");
        System.out.println("Nome: " + nome);
        System.out.println("Idade: " + idade + " anos");
        System.out.println("Profissão: " + profissao);
        System.out.println("Anos bissextos vividos: " + calcularIdadeEmAnosBissextos());
        System.out.println("=============================");
    }
}
