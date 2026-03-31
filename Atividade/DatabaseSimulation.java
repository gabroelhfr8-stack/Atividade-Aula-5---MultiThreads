public class DatabaseSimulation {

    public static void main(String[] args) throws InterruptedException {

        DatabaseAccessThread t1 = new DatabaseAccessThread("Thread-1", "SELECT * FROM usuarios");
        DatabaseAccessThread t2 = new DatabaseAccessThread("Thread-2", "SELECT * FROM produtos");
        DatabaseAccessThread t3 = new DatabaseAccessThread("Thread-3", "INSERT INTO pedidos VALUES (1, 'Novo')");
        DatabaseAccessThread t4 = new DatabaseAccessThread("Thread-4", "UPDATE clientes SET ativo = true");
        DatabaseAccessThread t5 = new DatabaseAccessThread("Thread-5", "DELETE FROM logs WHERE id = 10");

        t1.start();
        t2.start();
        t3.start();
        t4.start();
        t5.start();

        t1.join();
        t2.join();
        t3.join();
        t4.join();
        t5.join();

        System.out.println("\n--- Verificacao do Singleton ---");
        DatabaseConnectionManager a = DatabaseConnectionManager.getInstancia();
        DatabaseConnectionManager b = DatabaseConnectionManager.getInstancia();
        System.out.println("Instancia A: " + a.hashCode());
        System.out.println("Instancia B: " + b.hashCode());
        System.out.println(a == b ? "Singleton OK!" : "ERRO: instancias diferentes!");
    }
}
