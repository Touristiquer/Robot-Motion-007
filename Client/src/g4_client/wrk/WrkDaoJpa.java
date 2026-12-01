/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package g4_client.wrk;

import g4_client.exceptions.DBException;
import java.util.List;
import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.OptimisticLockException;
import javax.persistence.Persistence;
import javax.persistence.Query;
import javax.persistence.RollbackException;
import org.eclipse.persistence.config.CascadePolicy;
import org.eclipse.persistence.config.HintValues;
import org.eclipse.persistence.config.QueryHints;

/**
 *
 * @author Kevin Martin
 * @version 1.0
 * @created 13-nov.-2023 13:34:37
 */
public class WrkDaoJpa {

    /**
     * Constructeur de la classe WrkDaoJpa. Initialise les références vers l'EntityManagerFactory, l'EntityManager et l'EntityTransaction à null.
     */
    public WrkDaoJpa() {
        this.emf = null;
        this.em = null;
        this.et = null;
    }
    
    
    /**
     * Connecte à la base de données.
     * @param pu Le nom de l'unité de persistance à utiliser pour se connecter à la base de données.
     * @throws DBException si une erreur de base de données se produit.
     */
    public void dbConnecter(String pu) throws DBException {
        try {
            emf = Persistence.createEntityManagerFactory(pu);
            em = emf.createEntityManager();
            et = em.getTransaction();
            if (!em.isOpen()) {
                throw new DBException("Erreur à l'ouverture de la db");
            }
        } catch (Exception ex) {
            throw new DBException(ex.getMessage());
        }
    }

    /**
     * Déconnecte de la base de données.
     * @throws DBException si une erreur de base de données se produit.
     */
    public void dbDeconnecter() throws DBException {
        try {
            em.close();
            emf.close();
            emf = null;
            em = null;
            et = null;
        } catch (Exception ex) {
            throw new DBException(ex.getMessage());
        }
    }

    /**
     * Vérifie si la base de données est connectée.
     * @return true si la base de données est connectée, false sinon.
     */
    public boolean dbEstConnectee() {
        return (emf != null) && (em != null) && em.isOpen();
    }

    /**
     * Ajoute une entité à la base de données.
     * @param e L'entité à ajouter.
     * @throws DBException si une erreur de base de données se produit.
     */
    public <E> void dbCreer(E e) throws DBException {
        try {
            et.begin();
            em.persist(e);
            et.commit();
        } catch (Exception ex) {
            et.rollback();
            throw new DBException(ex.getMessage());
        }
    }

    /**
     * Modifie une entité dans la base de données.
     * @param e L'entité à modifier.
     * @throws DBException si une erreur de base de données se produit.
     */
    public <E> void dbModifier(E e) throws DBException {
        try {
            et.begin();
            em.merge(e);
            et.commit();
        } catch (OptimisticLockException ex) {
            if (et.isActive()) {
                et.rollback();
            }
            throw new DBException("Veuillez recharger les données, cette information a été modifiée ou supprimée depuis sa dernière lecture");
//            throw new DBException("OptimisticLockException: " + ex.getMessage());
        } catch (RollbackException ex) {
            if (et.isActive()) {
                et.rollback();
            }
            if (ex.getCause() instanceof OptimisticLockException) {
                throw new DBException("Veuillez recharger les données, cette information a été modifiée ou supprimée depuis sa dernière lecture");
//                throw new DBException("OptimisticLockException (2): " + ex.getMessage());
            } else {
                throw new DBException("RollbackException: " + ex.getMessage());
            }
        } catch (Exception ex) {
            et.rollback();
            throw new DBException(ex.getMessage());
        }
    }

     /**
     * Supprime une entité dans la base de données.
     * @param e L'entité à supprimer.
     * @throws DBException si une erreur de base de données se produit.
     */
    public <E> void dbSupprimer(E e) throws DBException {
        if (e != null) {
            try {
                et.begin();
                em.remove(e);
                et.commit();
            } catch (OptimisticLockException | RollbackException ex) {
                et.rollback();
                throw new DBException("concurrence de mise à jour : " + ex.getMessage());
            } catch (Exception ex) {
                et.rollback();
                throw new DBException(ex.getMessage());
            }
        }
    }

    /**
     * Lit toutes les entités d'une table dans la base de données.
     * @param cl La classe correspondant à la table à lire.
     * @return Une liste d'entités correspondant à toutes les entités dans la table spécifiée.
     * @throws DBException si une erreur de base de données se produit.
     */
    public <E> List<E> dbListeLire(Class cl) throws DBException {
        try {
            String jpql = "SELECT e FROM " + cl.getSimpleName() + " e";
            Query query = em.createQuery(jpql);

            query.setHint(QueryHints.REFRESH, HintValues.TRUE);// Données de la BD et pas du cache de JPA
            query.setHint(QueryHints.REFRESH_CASCADE, CascadePolicy.CascadeAllParts);// y.c. relations

            List<E> elements = query.getResultList();
            for (E element : elements) {
                em.refresh(element);
            }
            return elements;
        } catch (Exception ex) {
            throw new DBException(ex.getMessage());
        }
    }

    /**
     * Lit une entité dans la base de données en utilisant sa clé primaire.
     * @param cl La classe correspondant à l'entité à lire.
     * @param pk La clé primaire correspondant à l'entité à lire.
     * @return L'entité correspondant à la clé primaire spécifiée, ou null si l'entité n'existe pas dans la base de données.
     * @throws DBException si une erreur de base de données se produit.
     */
    public <E, PK> E dbLire(Class cl, PK pk) throws DBException {
        Object e = null;
        try {
            e = em.find(cl, pk);
            if (e != null) {
                em.refresh(e);
            }
        } catch (Exception ex) {
            throw new DBException(ex.getMessage());
        }
        return (E) e;
    }

    private EntityManagerFactory emf;
    private EntityManager em;
    private EntityTransaction et;
}
