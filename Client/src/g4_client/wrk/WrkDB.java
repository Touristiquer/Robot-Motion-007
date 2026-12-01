package g4_client.wrk;

import g4_client.beans.Photo;
import g4_client.exceptions.DBException;
import java.util.List;

/**
 * @author Kevin Martin
 * @version 1.0
 * @created 13-nov.-2023 13:34:37
 */
public class WrkDB {

    private List<Photo> listePhotos;
    private WrkDaoJpa refDB;

    /**
     * Constructeur de la classe WrkDB. Initialise une référence vers la classe WrkDaoJpa.
     */
    public WrkDB() {
        this.refDB = new WrkDaoJpa();
    }

     /**
     * Ajoute une photo à la base de données.
     * @param photo La photo à ajouter.
     * @return true si l'entité a bien pu s'ajouter dans la base de données et false dans le cas contraire.
     * @throws DBException si une erreur de base de données se produit.
     */
    public boolean ajouterPhoto(Photo photo) throws DBException {
        refDB.dbCreer(photo);
        return false;
    }

     /**
     * Vérifie si la base de données est connectée.
     * @param pu pu
     * @throws DBException si une erreur de base de données se produit.
     */
    public void dbConnectee(String pu) throws DBException {
        refDB.dbConnecter(pu);
    }

    /**
     * Déconnecte de la base de données.
     * @throws DBException si une erreur de base de données se produit.
     */
    public void dbDeconnectee() throws DBException {
        refDB.dbDeconnecter();
    }

    /**
     * Lit toutes les entités d'une table de la base de données.
     * @return Une liste des entités lues.
     * @throws DBException si une erreur de base de données se produit.
     */
    public List<Photo> lireListePhotos() throws DBException {
        return refDB.dbListeLire(Photo.class);
    }
    
    /**
     * Vérifie si la base de données est connectée.
     * @return true si la base de données est connectée et false dans le cas contraire.
     */
    public boolean dbEstConnectee(){
        return refDB.dbEstConnectee();
    }

    /**
     * Lit une photo à partir d'une clé primaire.
     * @param pkPhoto La clé primaire de la photo à lire.
     * @return La photo lue.
     * @throws DBException si une erreur de base de données se produit.
     */
    public Photo dbLirePhoto(Integer pkPhoto) throws DBException {
        return refDB.dbLire(Photo.class, pkPhoto);
    }
}//end WrkDB
