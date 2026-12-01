package g4_client.exceptions;

/**
 * Base de toute exception gérée par notre programme.
 *
 * @author <a href="mailto:paul.friedli@edufr.ch">Paul Friedli</a>
 * @version 1.0.0
 */
public class DBException extends Exception {

    public DBException( String msg ) {
        super( msg );
    }
}
