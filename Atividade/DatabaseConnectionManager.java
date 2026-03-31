public class DatabaseConnectionManager {

    private static DatabaseConnectionManager instancia = null;
    private String url = "jdbc:mysql://localhost:3306/banco";

    private DatabaseConnectionManager() {
        System.out.println("Conexao criada: " + url);
    }

    public static synchronized DatabaseConnectionManager getInstancia() {
        if (instancia == null) {
            instancia = new DatabaseConnectionManager();
        }
        return instancia;
    }

    public void executarConsulta(String sql, String nomeThead) {
        try {
            Thread.sleep(100);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        System.out.println("[" + nomeThead + "] executou: " + sql);
    }

    public String getUrl() {
        return url;
    }
}
