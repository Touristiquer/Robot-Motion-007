package g4_server.ihm;

import com.phidget22.PhidgetException;
import com.phidget22.RFID;
import com.phidget22.RFIDTagEvent;
import com.phidget22.RFIDTagListener;
import com.phidget22.RFIDTagLostEvent;
import com.phidget22.RFIDTagLostListener;
import g4_server.beans.Identification;
import g4_server.ctrl.Ctrl;
import g4_server.ctrl.ICtrlIhm;
import g4_server.wrk.Wrk;
import java.io.ByteArrayInputStream;
import java.net.SocketException;
import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;
import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.ListView;
import javafx.scene.control.Tab;
import javafx.scene.control.TabPane;
import javafx.scene.control.TextArea;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.stage.WindowEvent;

/**
 *
 * @author Romain Benedetti
 */
public class InterfaceController implements Initializable, ItfIhmCtrl {

    @FXML
    private Tab tabInterface;
    @FXML
    private ImageView mdvStreamServeur;
    @FXML
    private Button mdvStreamServer;
    @FXML
    private Button btnConnexionRobot;
    @FXML
    private Button btnDeconnexionMateriel;
    @FXML
    private Button btnDeconnexionRobot;
    @FXML
    private Button btnAjouterBadge;
    @FXML
    private Button btnQuitter;
    @FXML
    private Tab tabBadge;
    @FXML
    private Button btnSupprimerBadge;
    @FXML
    private TextArea txaBadge;
    @FXML
    private ListView<String> lsvId;

    private ICtrlIhm refCtrl;
    @FXML
    private Button btnGoAdd;
    @FXML
    private TabPane tabPane;

    public InterfaceController() throws SocketException {
        Ctrl ctrl = new Ctrl(new Wrk(), this);
        this.refCtrl = ctrl;
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {

    }

    @FXML
    private void onMdvStreamServer(ActionEvent event) {
        refCtrl.demarrerServeur();
        btnConnexionRobot.setDisable(false);
        btnDeconnexionMateriel.setDisable(false);
        System.out.println("ok");
    }

    @FXML
    private void onBtnDecoMateriel(ActionEvent event) {
        refCtrl.arreterServeur();
        refCtrl.dbDeconnectee();
        btnConnexionRobot.setDisable(true);
        btnDeconnexionMateriel.setDisable(true);
        System.out.println("ok");
    }

    @FXML
    private void onBtnCoRobot(ActionEvent event) {
        refCtrl.connectToRobot();
        btnDeconnexionRobot.setDisable(false);
    }

    @FXML
    private void onBtnDecoRobot(ActionEvent event) {
        refCtrl.deconnectRobot();
        btnDeconnexionRobot.setDisable(true);
    }

    @FXML
    private void onBtnQuitter(ActionEvent event) {
        refCtrl.quitter();
    }

    @FXML
    private void OnBtnAjouterBadge(ActionEvent event) {
        refCtrl.ajouterBadge();
    }

    @FXML
    private void OnBtnGoAdd(ActionEvent event) {
        tabPane.getSelectionModel().select(tabBadge);
    }

    @FXML
    private void OnbtnSuppBadge(ActionEvent event) {
        refCtrl.supprimerBadge();
    }

    @Override
    public void showImage(byte[] wr) {
        mdvStreamServeur.setImage(new Image(new ByteArrayInputStream(wr)));
    }

    public void setShowBadge(String idBadge) {
        txaBadge.setText("Scannez votre Badge : ");
        if (idBadge == "Badge déconnecté") {
            Platform.runLater(() -> {
                txaBadge.setText("Scannez votre Badge : ");
                btnGoAdd.setDisable(true);
                tabBadge.setDisable(true);
            });
        } else {
            btnGoAdd.setDisable(false);
            Platform.runLater(() -> {
                txaBadge.setText(txaBadge.getText() + "\n" + idBadge);
                tabBadge.setDisable(false);
            });
        }

    }

    @Override
    public void showIds(List<String> id) {
        lsvId.getItems().setAll(id);

    }

}
