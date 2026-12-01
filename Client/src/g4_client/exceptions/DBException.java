package g4_client.exceptions;

/**
 * Base de toute exception gérée par notre programme.
 *
 * @author Romain Benedetti, Kevin Martin
 * @version 1.0.0
 */
public class DBException extends Exception {

    public DBException( String msg ) {
        super( msg );
    }
}
