package g4_server.wrk;

import g4_server.database.exceptions.DBException;
import java.util.List;
import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;
import javax.persistence.Query;
import javax.persistence.RollbackException;

import g4_server.beans.Identification;

/**
 * La classe WrkDaoJpa gère les opérations de la base de données en utilisant du
 * JPA. Elle permet de connecter et déconnecter la base de données, lire les
 * comptes, lire un compte par identifiant, créer un nouvel identifiant et
 * supprimer un identifiant de la base de données.
 *
 * @author Romain Benedetti
 */
public class WrkDaoJpa {

    private EntityManagerFactory emf;
    private EntityManager em;
    private EntityTransaction et;

    private List<Identification> listeComptes;

    /**
     * Constructeur de la classe WrkDaoJpa. Initialise les attributs de la
     * classe.
     */
    public WrkDaoJpa() {
        emf = null;
        em = null;
        et = null;
    }

    /**
     * Méthode pour connecter la base de données.
     *
     * @param pu Le nom de l'unité de persistance.
     * @throws DBException Une exception est levée en cas d'erreur lors de la
     * connexion à la base de données.
     */
    public void dbConnecter(String pu) throws DBException {
        try {
            emf = Persistence.createEntityManagerFactory(pu);
            em = emf.createEntityManager();
            et = em.getTransaction();
            if (!em.isOpen()) {
                throw new DBException("Erreur à l'ouverture de la base de données");
            }
        } catch (Exception ex) {
            throw new DBException(ex.getMessage());
        }
    }

    /**
     * Méthode pour déconnecter la base de données.
     *
     * @throws DBException Une exception est levée en cas d'erreur lors de la
     * déconnexion de la base de données.
     */
    public void dbDeconnecter() throws DBException {
        em.close();
        emf.close();
    }

    /**
     * Méthode pour vérifier si la base de données est connectée.
     *
     * @return true si la base de données est connectée, false sinon.
     */
    public boolean dbEstConnectee() {
        return em.isOpen();
    }

    /**
     * Méthode pour lire tous les comptes de la base de données.
     *
     * @return Une liste d'objets Identification représentant les comptes.
     * @throws DBException Une exception est levée en cas d'erreur lors de la
     * lecture des comptes.
     */
    public List<Identification> dbLireCompte() throws DBException {
        try {
            Query query = em.createNamedQuery("Identification.findAll");
            listeComptes = query.getResultList();
        } catch (Exception e) {
            throw new DBException(e.getMessage());
        }
        return listeComptes;
    }

    /**
     * Méthode pour lire un compte par son identifiant.
     *
     * @param id L'identifiant du compte.
     * @return Un objet Identification représentant le compte correspondant à
     * l'identifiant.
     * @throws DBException Une exception est levée en cas d'erreur lors de la
     * lecture du compte.
     */
    public Identification dbLireId(String id) throws DBException {
        Identification ident = new Identification();
        try {
            Query query = em.createNamedQuery("Identification.findById");
            query.setParameter("id", id);
            ident = (Identification) query.getSingleResult();
        } catch (Exception e) {
            throw new DBException(e.getMessage());
        }
        return ident;
    }

    /**
     * Méthode générique pour créer un nouvel identifiant dans la base de
     * données.
     *
     * @param id L'objet Identification à créer.
     * @throws DBException Une exception est levée en cas d'erreur lors de la
     * création de l'identifiant.
     */
    public <E> void dbCreerId(E id) throws DBException {
        try {
            et.begin();
            em.persist(id);
            et.commit();
        } catch (Exception e) {
            et.rollback();
            throw new DBException(e.getMessage());
        }
    }

    /**
     * Méthode générique pour supprimer un identifiant de la base de données.
     *
     * @param id L'objet Identification à supprimer.
     * @throws DBException Une exception est levée en cas d'erreur lors de la
     * suppression de l'identifiant.
     */
    public <E> void dbSupprimerId(E id) throws DBException {
        if (id != null) {
            try {
                et.begin();
                em.remove(id);
                et.commit();
            } catch (RollbackException ex) {
                et.rollback();
                throw new DBException("Erreur de concurrence de mise à jour : " + ex.getMessage());
            } catch (Exception ex) {
                et.rollback();
                throw new DBException(ex.getMessage());
            }
        }
    }
}
