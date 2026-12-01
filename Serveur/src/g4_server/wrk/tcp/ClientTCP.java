package g4_server.wrk.tcp;

import com.sun.security.ntlm.Client;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.net.Socket;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * La classe ClientTCP représente un client TCP connecté au serveur. Elle étend
 * la classe Thread pour permettre l'exécution simultanée de plusieurs clients.
 * La communication avec le client se fait via des flux d'entrée et de sortie.
 *
 * @author Romain Benedetti
 * @version 1.0
 * @created 13-nov.-2023 F10:50:19
 */
public class ClientTCP extends Thread {

    private ItfServerTCPClientTCP refServerTCP;

    private volatile boolean running;
    private volatile Socket socket;
    private volatile BufferedReader in;
    private volatile BufferedWriter out;

    /**
     * Constructeur de la classe ClientTCP.
     *
     * @param name Le nom du client.
     * @param socket Le socket du client.
     * @param refServerTCP Une référence vers l'interface du serveur TCP.
     */
    public ClientTCP(String name, Socket socket, ServerTCP refServerTCP) {
        super(name);
        this.socket = socket;
        running = false;
        this.refServerTCP = refServerTCP;
    }

    /**
     * Met en pause l'exécution du thread pendant la durée spécifiée.
     *
     * @param ms Le temps en millisecondes à attendre.
     */
    public void attendre(long ms) {
        try {
            sleep(ms);
        } catch (InterruptedException ex) {
            Logger.getLogger(ClientTCP.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    /**
     * Méthode exécutée lors du démarrage du thread. Elle initialise les flux
     * d'entrée et de sortie et gère la communication avec le client.
     */
    @Override
    public void run() {
        running = true;
        try {
            in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            out = new BufferedWriter(new OutputStreamWriter(socket.getOutputStream()));

            while (running) {
                String msg = in.readLine();
                if (msg != null) {
                    refServerTCP.recevoirMessage(msg);
                } else {
                    running = false;
                }
                attendre(10);
            }
            refServerTCP.removeClient(this);
            socket.close();
        } catch (IOException ex) {
        }

    }

    /**
     * Envoie un message au client en écrivant dans le flux de sortie.
     *
     * @param msg Le message à envoyer.
     */
    public void ecrire(String msg) {
        try {
            out.write(msg + "\n");
            out.flush();
        } catch (IOException ex) {
            Logger.getLogger(Client.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    /**
     * Vérifie si le client est en cours d'exécution.
     *
     * @return true si le client est en cours d'exécution, sinon false.
     */
    public boolean isRunning() {
        return running;
    }

    /**
     * Modifie l'état d'exécution du client.
     *
     * @param running Le nouvel état d'exécution du client.
     */
    public void setRunning(boolean running) {
        this.running = running;
    }

}
