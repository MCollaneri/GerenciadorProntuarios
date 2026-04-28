public class Paciente {
    private int id; // Novo campo para o banco de dados
    private String nome;
    private String especie;
    private double peso;
    private String historico;

    // Construtor atualizado
    public Paciente(String nome, String especie, double peso, String historico) {
        this.nome = nome;
        this.especie = especie;
        this.peso = peso;
        this.historico = historico;
    }

    // Métodos para o banco de dados usar (Getters)
    public String getNome() { return nome; }
    public String getEspecie() { return especie; }
    public double getPeso() { return peso; }
    public String getHistorico() { return historico; }
}