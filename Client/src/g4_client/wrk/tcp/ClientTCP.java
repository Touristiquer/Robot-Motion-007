package g4_client.wrk.tcp;

import g4_client.wrk.Wrk;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.net.SocketAddress;
import java.net.SocketTimeoutException;

/**
 * @author Kevin Martin
 * @version 1.0
 * @created 13-nov.-2023 13:34:37
 */
public class ClientTCP extends Thread {

    private BufferedReader in;
    private BufferedWriter out;
    private ITFWrkClientTCP refWrk;
    private volatile boolean running;
    private volatile Socket socket;

    /**
     * Constructeur de la classe ClientTCP.
     *
     * @param refWrk une référence à l'interface ITFWrkClientTCP
     */
    public ClientTCP(Wrk refWrk) {
        this.refWrk = refWrk;
    }

    /**
     * Attend pendant le nombre de millisecondes spécifié.
     *
     * @param ms le nombre de millisecondes à attendre
     */
    public void attendre(long ms) {
        try {
            sleep(ms);
        } catch (InterruptedException ex) {
            System.out.println("Erreur dans sleep");
        }
    }

    /**
     * Exécute la boucle principale du thread.
     * 
     * Lit les messages reçus et les transmet à la méthode userCo de l'interface ITFWrkClientTCP.
     */
    public void run() {
        running = true;
        while (running) {
            if (socket != null && in != null) {
                if (socket.isConnected() && !(socket.isClosed())) {
                    String message = lireMessages();
                    if (message != null) {
                        System.out.println(message);
                        refWrk.userCo(message);
                    } else {
                        
                    }
                }
            }
            attendre(10);
        }
    }

    /**
     * Tente de se connecter à un serveur distant.
     *
     * @param IP l'adresse IP du serveur distant
     * @param port le port sur lequel se connecter
     * @return true si la connexion est établie, false sinon
     */
    public boolean seConnecterAuServeur(String IP, int port) {
        boolean result = false;

        try {
            SocketAddress sockaddr = new InetSocketAddress(InetAddress.getByName(IP), port);
            // Create your socket
            socket = new Socket();
            socket.connect(sockaddr, 1000);
            out = new BufferedWriter(new OutputStreamWriter(socket.getOutputStream()));
            in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            System.out.println("Connexion établie");
            result = true;
        } catch (SocketTimeoutException ex) {
            // Rien car timeout
        } catch (Exception exc) {
            result = false;
        }

        return result;
    }

    /**
     * Ferme la connexion avec le serveur distant.
     */
    public void seDeconnecter() {
        if (socket != null) {
            try {
                socket.close();
                System.out.println("Deconnexion réussie");
            } catch (IOException ex) {
                System.out.println("Erreur de déconnexion");
            }
        }

        socket = null;
    }

    /**
     * Lit un message reçu depuis le serveur distant.
     *
     * @return le message reçu ou null si aucun message n'a été reçu
     */
    public String lireMessages() {
        String message = null;
        try {
            message = in.readLine();
            System.out.println(message);
        } catch (SocketTimeoutException ex) {
            // rien à faire timeout
        } catch (IOException ex) {
            // Rien à faire
        }
        return message;
    }

    /**
     * Envoie un message au serveur distant.
     *
     * @param message le message à envoyer
     */
    public void ecrireMessage(String message) {
        if (out != null) {
            try {
                out.write(message + "\n");
                out.flush();
                System.out.println(message);
            } catch (IOException ex) {
                System.out.println("Erreur dans l'écriture du message.");
            }
        }
    }
    
    /**
     * Modifie l'état du thread en cours d'exécution afin de l'arreter.
     *
     * @param run true pour démarrer le thread, false pour l'arrêter
     */
    public void setRunning(boolean run) {
        running = run;
    }
}//end ClientTCP
