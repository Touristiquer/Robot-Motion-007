package g4_server.wrk.tcp;

import g4_server.wrk.ITFWrkServerTCP;
import g4_server.wrk.Wrk;
import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.util.ArrayList;

/**
 * La classe ServerTCP représente un serveur TCP capable de gérer la connexion
 * de clients TCP. Elle implémente l'interface ItfServerTCPClientTCP et
 * s'exécute dans un thread séparé pour accepter les connexions entrantes.
 *
 * @author Romain Benedetti
 * @version 1.0
 * @created 13-nov.-2023 10:50:19
 */
public class ServerTCP extends Thread implements ItfServerTCPClientTCP {

    private ITFWrkServerTCP refServerTCP;

    private volatile ArrayList<ClientTCP> clients;
    private volatile boolean running;
    private volatile ServerSocket serverSocket;

    /**
     * Constructeur de la classe ServerTCP.
     *
     * @param refServerTCP Une référence vers l'interface du travailleur TCP du
     * serveur.
     */
    public ServerTCP(Wrk refServerTCP) {
        clients = new ArrayList<>();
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
        }
    }

    /**
     * Démarre le serveur en créant un objet ServerSocket sur le port 8000 avec
     * un timeout de 1 seconde.
     */
    public void demarrerServeur() {
        try {
            serverSocket = new ServerSocket(8000);
            serverSocket.setSoTimeout(1000);
            System.out.println("Serveur démarré");
        } catch (IOException ex) {
            System.out.println("Erreur dans le démarrage du serveur.");
        } catch (Exception exc) {
            System.out.println("Erreur dans la création du serveur");
        }
    }

    /**
     * Arrête le serveur en fermant le ServerSocket.
     */
    public void arreterServeur() {
        try {
            serverSocket.close();
        } catch (IOException ex) {
            System.out.println("Erreur dans l'arrêt du serveur.");
        }
    }

    /**
     * Méthode exécutée lors du démarrage du thread. Elle accepte les connexions
     * entrantes et crée un objet ClientTCP pour chaque client connecté.
     */
    @Override
    public void run() {
        running = true;
        while (running) {
            try {
                synchronized (serverSocket) {
                    Socket socketClient = serverSocket.accept();
                    ClientTCP client = new ClientTCP(socketClient.getInetAddress().getHostAddress(), socketClient, this);
                    clients.add(client);
                    client.start();
                    System.out.println("Client connecté (" + socketClient.getInetAddress().getHostAddress() + ")");
                    attendre(10);
                }
            } catch (SocketTimeoutException ex) {
                System.out.println("timeout");
            } catch (IOException exc) {
                System.out.println("Erreur dans la connexion d'un client.");
            }
        }
        for (ClientTCP client : clients) {
            if (client != null) {
                client.setRunning(false);
                try {
                    client.join();
                    client = null;
                } catch (InterruptedException ex) {
                }
            }
        }
        System.gc();
        System.out.println("Serveur fermé");
    }

    /**
     * Méthode appelée pour recevoir un message de la part d'un client. Elle
     * transmet le message à tous les clients connectés.
     *
     * @param msg Le message reçu.
     */
    @Override
    public void recevoirMessage(String msg) {
        for (ClientTCP client : clients) {
            refServerTCP.recevoirRequette(msg);
        }
    }

    /**
     * Méthode appelée pour écrire un message à tous les clients connectés.
     *
     * @param msg Le message à envoyer.
     */
    @Override
    public void ecrireMessage(String msg) {
        for (ClientTCP client : clients) {
            client.ecrire(msg);
        }
    }

    /**
     * Supprime un client de la liste des clients connectés.
     *
     * @param client Le client à supprimer.
     */
    public void removeClient(ClientTCP client) {
        clients.remove(client);
    }

    /**
     * Vérifie si le serveur est en cours d'exécution.
     *
     * @return `true` si le serveur est en cours d'exécution, sinon `false`.
     */
    public boolean isRunning() {
        return running;
    }

    /**
     * Modifie l'état d'exécution du serveur.
     *
     * @param running Le nouvel état d'exécution du serveur.
     */
    public void setRunning(boolean running) {
        this.running = running;
    }
}
