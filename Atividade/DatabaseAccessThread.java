public class DatabaseAccessThread extends Thread {

    private String consulta;

    public DatabaseAccessThread(String nome, String consulta) {
        super(nome);
        this.consulta = consulta;
    }

    @Override
    public void run() {
        DatabaseConnectionManager gerenciador = DatabaseConnectionManager.getInstancia();
        System.out.println("[" + getName() + "] hashCode da instancia: " + gerenciador.hashCode());
        gerenciador.executarConsulta(consulta, getName());
    }
}
