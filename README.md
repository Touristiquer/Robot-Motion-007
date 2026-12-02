# Robot Motion 007

Piloter un robot à distance avec les mains : un client Java lit les gestes d'un capteur Leap Motion et un pavé tactile Phidget, et les envoie à un serveur qui commande le robot.

Projet de groupe des modules 306 (« Réaliser un petit projet informatique ») et 326 (« Développer et implémenter orienté objets »), École des métiers de Fribourg (EMF), 2023.

> **À propos de ce dépôt** : projet réalisé à deux, Romain Benedetti et Kevin Martin, du début à la fin ; seules les bibliothèques fournies par l'école pour le robot ne sont pas de nous. Le code n'était pas sur GitHub à l'époque : je l'ai importé ici en 2026, en un seul commit, pour que le projet puisse être consulté, puis j'ai mis nos deux noms comme auteurs dans les fichiers.

## Fonctionnement

- **Identification** : l'utilisateur présente son badge RFID au lecteur Phidget. Le serveur vérifie le badge dans sa base de données avant d'autoriser le pilotage.
- **Pilotage** : le capteur Leap Motion suit la position de la main (avec une étape de calibration) et le pavé tactile Phidget sert de commandes complémentaires. Le client transmet les ordres au serveur.
- **Robot** : le serveur relaie les ordres au robot et récupère les photos de sa caméra, qui sont compressées, renvoyées au client et enregistrées.
- **Journal** : les connexions et les actions sont enregistrées en base de données, côté serveur comme côté client.

## Technologies

- Java 17, JavaFX (interfaces client et serveur)
- Communication client-serveur en TCP et UDP
- JPA (EclipseLink) et MySQL
- Leap Motion, Phidget (RFID et pavé tactile)
- Architecture en couches : IHM, contrôleur, workers, beans
- Projets NetBeans (Ant)

## Structure

```
Client/    application de pilotage (Leap Motion, Phidget, connexion au serveur)
Serveur/   serveur de contrôle du robot (identification, ordres, photos, journal)
db/        schéma de la base de données du serveur
```

## Dépendances

Les librairies ne sont pas incluses dans ce dépôt : JavaFX 17, EclipseLink, le pilote MySQL, les SDK Leap Motion et Phidget, et l'API du robot fournie par l'école. La configuration de la base se trouve dans `*/src/META-INF/persistence.xml`.

## Équipe

Romain Benedetti et Kevin Martin.
