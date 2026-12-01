/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package g4_client;

import g4_client.ctrl.Ctrl;
import g4_client.ihm.ItfviewController;
import g4_client.wrk.Wrk;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

/**
 *
 * @author Kevin Martin
 */
public class G4_Client extends Application {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage) throws Exception {
         // Charge le fichier FXML
        FXMLLoader loader = new FXMLLoader(getClass().getResource("ihm/Itfview.fxml"));
        Parent root = loader.load();
        ItfviewController controller = loader.getController();
        
        controller.setRefCtrl(new Ctrl(new Wrk(), controller));
        controller.initItf();
        // Crée la scène
        Scene scene = new Scene(root);

        // Configure le stage (fenêtre principale)
        stage.setTitle("Client-G4");
        stage.setScene(scene);
        stage.show();
    }
    
}
