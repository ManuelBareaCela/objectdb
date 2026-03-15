package dao;

import conexion.conexionDB;
import modelo.Cliente;

import javax.persistence.EntityManager;
import javax.persistence.TypedQuery;
import java.time.LocalDate;
import java.util.List;

public class ClienteDAO {

  
    public Cliente crear(Cliente cliente) {
        EntityManager em = conexionDB.getEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(cliente);
            em.getTransaction().commit();
            System.out.println("[DAO] Cliente creado con ID: " + cliente.getId());
            return cliente;
        } catch (Exception e) {
            em.getTransaction().rollback();
            System.err.println("[DAO] Error al crear cliente: " + e.getMessage());
            throw e;
        } finally {
            em.close();
        }
    }

  
    public Cliente buscarPorId(Long id) {
        EntityManager em = conexionDB.getEntityManager();
        try {
            Cliente c = em.find(Cliente.class, id);
            if (c == null) {
                System.out.println("[DAO] No se encontró cliente con ID: " + id);
            }
            return c;
        } finally {
            em.close();
        }
    }

 
    public List<Cliente> listarTodos() {
        EntityManager em = conexionDB.getEntityManager();
        try {
            TypedQuery<Cliente> q = em.createQuery(
                "SELECT c FROM Cliente c", Cliente.class);
            return q.getResultList();
        } finally {
            em.close();
        }
    }

 
    public List<Cliente> buscarPorNombre(String nombre) {
        EntityManager em = conexionDB.getEntityManager();
        try {
            TypedQuery<Cliente> q = em.createQuery(
                "SELECT c FROM Cliente c WHERE LOWER(c.nombre) LIKE :nombre",
                Cliente.class);
            q.setParameter("nombre", "%" + nombre.toLowerCase() + "%");
            return q.getResultList();
        } finally {
            em.close();
        }
    }

  
    public Cliente actualizar(Cliente cliente) {
        EntityManager em = conexionDB.getEntityManager();
        try {
            em.getTransaction().begin();
            Cliente clienteActualizado = em.merge(cliente);
            em.getTransaction().commit();
            System.out.println("[DAO] Cliente actualizado: ID " + cliente.getId());
            return clienteActualizado;
        } catch (Exception e) {
            em.getTransaction().rollback();
            System.err.println("[DAO] Error al actualizar cliente: " + e.getMessage());
            throw e;
        } finally {
            em.close();
        }
    }

    
    public Cliente registrarVisita(Long idCliente, LocalDate fecha) {
        EntityManager em = conexionDB.getEntityManager();
        try {
            em.getTransaction().begin();
            Cliente c = em.find(Cliente.class, idCliente);
            if (c == null) {
                em.getTransaction().rollback();
                System.out.println("[DAO] Cliente no encontrado para registrar visita. ID: " + idCliente);
                return null;
            }
            c.addVisita(fecha);
            em.getTransaction().commit();
            System.out.println("[DAO] Visita " + fecha + " registrada para cliente ID: " + idCliente);
            return c;
        } catch (Exception e) {
            em.getTransaction().rollback();
            System.err.println("[DAO] Error al registrar visita: " + e.getMessage());
            throw e;
        } finally {
            em.close();
        }
    }

  
    public boolean eliminar(Long id) {
        EntityManager em = conexionDB.getEntityManager();
        try {
            em.getTransaction().begin();
            Cliente c = em.find(Cliente.class, id);
            if (c == null) {
                em.getTransaction().rollback();
                System.out.println("[DAO] Cliente no encontrado para eliminar. ID: " + id);
                return false;
            }
            em.remove(c);
            em.getTransaction().commit();
            System.out.println("[DAO] Cliente eliminado. ID: " + id);
            return true;
        } catch (Exception e) {
            em.getTransaction().rollback();
            System.err.println("[DAO] Error al eliminar cliente: " + e.getMessage());
            throw e;
        } finally {
            em.close();
        }
    }
}