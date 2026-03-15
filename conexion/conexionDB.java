package conexion;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;


public class conexionDB {

    private static final String PERSISTENCE_UNIT = "clientes-pu";

 
    private static EntityManagerFactory emf;


    private conexionDB() {}

    public static void init() {
        if (emf == null || !emf.isOpen()) {
            emf = Persistence.createEntityManagerFactory(PERSISTENCE_UNIT);
            System.out.println("[ConexionDB] Fábrica de EntityManager creada.");
        }
    }

  
    public static void close() {
        if (emf != null && emf.isOpen()) {
            emf.close();
            System.out.println("[ConexionDB] Fábrica de EntityManager cerrada.");
        }
    }

    
    public static EntityManager getEntityManager() {
        if (emf == null || !emf.isOpen()) {
            throw new IllegalStateException(
                "La fábrica de EntityManager no está inicializada. " +
                "Llama a ConexionDB.init() antes de usarla.");
        }
        return emf.createEntityManager();
    }
}