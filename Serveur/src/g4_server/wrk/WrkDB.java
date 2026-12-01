package g4_server.wrk;

import g4_server.beans.Identification;
import g4_server.database.exceptions.DBException;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

/**
 * La classe `WrkDB` agit comme une couche intermédiaire entre l'interface
 * utilisateur et la gestion des opérations sur la base de données à l'aide de
 * JPA (Java Persistence API). Elle utilise la classe `WrkDaoJpa` pour effectuer
 * les opérations sur la base de données.
 *
 * @author Romain Benedetti
 * @version 1.0
 * @created 13-nov.-2023 10:50:19
 */
public class WrkDB {

    private WrkDaoJpa refWrkJpa; // Référence vers la classe WrkDaoJpa pour la gestion de la base de données

    /**
     * Constructeur de la classe `WrkDB`. Initialise la référence vers la classe
     * `WrkDaoJpa`.
     */
    public WrkDB() {
        refWrkJpa = new WrkDaoJpa();
    }

    /**
     * Méthode pour connecter la base de données.
     *
     * @param pu Le nom de l'unité de persistance.
     * @throws DBException Une exception est levée en cas d'erreur lors de la
     * connexion à la base de données.
     */
    public void dbConnecter(String pu) throws DBException {
        refWrkJpa.dbConnecter(pu);
    }

    /**
     * Méthode pour vérifier si la base de données est connectée.
     *
     * @return `true` si la base de données est connectée, `false` sinon.
     */
    public boolean dbEstConnectee() {
        return refWrkJpa.dbEstConnectee();
    }

    /**
     * Méthode pour déconnecter la base de données.
     *
     * @throws DBException Une exception est levée en cas d'erreur lors de la
     * déconnexion de la base de données.
     */
    public void dbDeconnectee() throws DBException {
        refWrkJpa.dbDeconnecter();
    }

    /**
     * Méthode pour lire tous les comptes de la base de données.
     *
     * @return Une liste d'objets `Identification` représentant les comptes.
     * @throws DBException Une exception est levée en cas d'erreur lors de la
     * lecture des comptes.
     */
    public List<Identification> dbLireCompte() throws DBException {
        return refWrkJpa.dbLireCompte();
    }

    /**
     * Méthode pour lire un compte par son identifiant.
     *
     * @param id L'identifiant du compte.
     * @return Une chaîne de caractères indiquant si l'identifiant existe ou
     * non.
     * @throws DBException Une exception est levée en cas d'erreur lors de la
     * lecture du compte.
     */
    public String dbLireId(String id) throws DBException {
        String retour = "";
        Identification idVerif = refWrkJpa.dbLireId(id);
        if (idVerif == null) {
            retour = "nokBadge";
        } else {
            retour = "okBadge";
        }
        return retour;
    }

    /**
     * Méthode pour créer un nouvel identifiant dans la base de données.
     *
     * @param id L'identifiant à créer.
     * @throws DBException Une exception est levée en cas d'erreur lors de la
     * création de l'identifiant.
     */
    public void dbCreerId(String id) throws DBException {
        Date dateActuelle = new Date(Calendar.getInstance().getTime().getTime());
        Identification badge = new Identification(id, dateActuelle);
        refWrkJpa.dbCreerId(badge);
    }

    /**
     * Méthode pour supprimer un identifiant de la base de données.
     *
     * @param id L'identifiant à supprimer.
     * @throws DBException Une exception est levée en cas d'erreur lors de la
     * suppression de l'identifiant.
     */
    public void dbSupprimerId(String id) throws DBException {
        Identification badge = refWrkJpa.dbLireId(id);
        refWrkJpa.dbSupprimerId(badge);
    }
}
