import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class Main {
    // Caminho do arquivo do banco de dados na sua pasta do VS Code
    private static final String URL_BANCO = "jdbc:sqlite:consultorio.db";

    public static void main(String[] args) {
        // Inicializa a tabela no banco de dados
        criarTabela();
        
        Scanner leitor = new Scanner(System.in);
        int opcao = 0;

        System.out.println("\n==================================");
        System.out.println("   SISTEMA DE PRONTUÁRIOS VET");
        System.out.println("==================================");
        
        System.out.println("1 - Cadastrar novo prontuário");
        System.out.println("2 - Ver todos os prontuários");
        System.out.println("3 - Sair");
        System.out.print("Escolha uma opção: ");
        
        try {
            opcao = leitor.nextInt();
            leitor.nextLine(); // Limpa o buffer do teclado

            if (opcao == 1) {
                System.out.println("\n--- NOVO CADASTRO ---");
                System.out.print("Nome do Paciente: ");
                String nome = leitor.nextLine();
                
                System.out.print("Espécie: ");
                String especie = leitor.nextLine();
                
                System.out.print("Peso (kg): ");
                double peso = leitor.nextDouble();
                leitor.nextLine(); 
                
                System.out.print("Histórico: ");
                String historico = leitor.nextLine();
                
                Paciente p = new Paciente(nome, especie, peso, historico);
                salvarNoBanco(p);

            } else if (opcao == 2) {
                listarPacientes();
            } else {
                System.out.println("Sistema encerrado.");
            }
        } catch (Exception e) {
            System.out.println("Erro na entrada de dados. Tente usar ponto em vez de vírgula para o peso.");
        }

        leitor.close();
    }

    // Cria a tabela no SQLite se ela não existir
    public static void criarTabela() {
        String sql = "CREATE TABLE IF NOT EXISTS prontuarios (" +
                     "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                     "nome TEXT NOT NULL," +
                     "especie TEXT," +
                     "peso REAL," +
                     "historico TEXT" +
                     ");";

        try (Connection conn = DriverManager.getConnection(URL_BANCO);
             Statement stmt = conn.createStatement()) {
            stmt.execute(sql);
        } catch (SQLException e) {
            System.out.println("Erro ao conectar ao banco: " + e.getMessage());
        }
    }

    // Salva um objeto Paciente no banco de dados
    public static void salvarNoBanco(Paciente p) {
        String sql = "INSERT INTO prontuarios (nome, especie, peso, historico) VALUES (?, ?, ?, ?)";

        try (Connection conn = DriverManager.getConnection(URL_BANCO);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, p.getNome());
            pstmt.setString(2, p.getEspecie());
            pstmt.setDouble(3, p.getPeso());
            pstmt.setString(4, p.getHistorico());
            
            pstmt.executeUpdate();
            System.out.println("\n✓ Prontuário guardado com sucesso!");
        } catch (SQLException e) {
            System.out.println("Erro ao salvar: " + e.getMessage());
        }
    }

    // Busca e exibe todos os dados salvos no arquivo .db
    public static void listarPacientes() {
        String sql = "SELECT * FROM prontuarios";

        System.out.println("\n=== LISTA DE PACIENTES NO BANCO SQL ===");
        
        try (Connection conn = DriverManager.getConnection(URL_BANCO);
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                System.out.println("ID: " + rs.getInt("id") + 
                                   " | Nome: " + rs.getString("nome") + 
                                   " | Espécie: " + rs.getString("especie") + 
                                   " | Peso: " + rs.getDouble("peso") + "kg");
                System.out.println("Queixa: " + rs.getString("historico"));
                System.out.println("---------------------------------------");
            }
        } catch (SQLException e) {
            System.out.println("Erro ao ler banco de dados: " + e.getMessage());
        }
    }
}