package GestionTutorias.controlador;

import GestionTutorias.modelo.pojo.Usuario;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class FXMLPrincipalCoordinadorController implements Initializable {

    @FXML
    private Label lbNombre;

    
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO
    }    

    void inicializar(Usuario usuarioSesion){
        lbNombre.setText("Coordinador: " + usuarioSesion.getNombreCompleto());
    } 
    
    @FXML
    private void clicReportesCoor(ActionEvent event) {
    }

    @FXML
    private void clicEstudianteRiesCoor(ActionEvent event) {
    }

    @FXML
    private void clicAsigTutoCoor(ActionEvent event) {
    }



    @FXML
    private void clicRegistrarFecha(ActionEvent event) {
    }

    @FXML
    private void clicSalirCoor(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/GestionTutorias/vista/FXMLInicioSesion.fxml"));
            Parent root = loader.load();
            Scene scene = new Scene(root);
            Stage stage = (Stage) lbNombre.getScene().getWindow();
            stage.setScene(scene);
            stage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
