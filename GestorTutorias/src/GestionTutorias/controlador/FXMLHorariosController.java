package GestionTutorias.controlador;

import GestionTutorias.dominio.HorarioImp;
import GestionTutorias.modelo.pojo.Horario;
import GestionTutorias.utilidades.Utilidades;
import java.net.URL;
import java.sql.Time;
import java.util.HashMap;
import java.util.List;
import java.util.ResourceBundle;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

public class FXMLHorariosController implements Initializable {

    @FXML
    private ComboBox<String> cbDia;
    @FXML
    private ComboBox<String> cbHoraInicio;
    @FXML
    private ComboBox<String> cbMinutoInicio;
    @FXML
    private ComboBox<String> cbHoraFin;
    @FXML
    private ComboBox<String> cbMinutoFin;
    @FXML
    private TableView<Horario> tvHorarios;
    @FXML
    private TableColumn colDia;
    @FXML
    private TableColumn colInicio;
    @FXML
    private TableColumn colFin;

    private int idTutorSesion;
    private ObservableList<Horario> listaHorarios;

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        configurarTabla();
        cargarDatosCombo();
    }
    
    public void inicializar(int idTutor) {
        this.idTutorSesion = idTutor;
        cargarHorarios();
    }

    private void configurarTabla() {
        colDia.setCellValueFactory(new PropertyValueFactory("diaSemana"));
        colInicio.setCellValueFactory(new PropertyValueFactory("horaInicio"));
        colFin.setCellValueFactory(new PropertyValueFactory("horaFin"));
    }

    private void cargarDatosCombo() {
        ObservableList<String> dias = FXCollections.observableArrayList(
                "Lunes", "Martes", "Miércoles", "Jueves", "Viernes", "Sábado");
        cbDia.setItems(dias);

        ObservableList<String> horas = FXCollections.observableArrayList();
        for (int i = 7; i <= 20; i++) { 
            horas.add(String.format("%02d", i));
        }
        cbHoraInicio.setItems(horas);
        cbHoraFin.setItems(horas);

        ObservableList<String> minutos = FXCollections.observableArrayList("00", "30");
        cbMinutoInicio.setItems(minutos);
        cbMinutoFin.setItems(minutos);
    }

    private void cargarHorarios() {
        HashMap<String, Object> respuesta = HorarioImp.obtenerHorarios(idTutorSesion);
        
        if (!(boolean) respuesta.get("error")) {
            List<Horario> listaBD = (List<Horario>) respuesta.get("horarios");
            listaHorarios = FXCollections.observableArrayList(listaBD);
            tvHorarios.setItems(listaHorarios);
        } else {
            Utilidades.mostrarAlertaSimple("Error", (String) respuesta.get("mensaje"), Alert.AlertType.ERROR);
        }
    }

    @FXML
    private void clicGuardar(ActionEvent event) {
        if (validarCampos()) {
            Horario nuevoHorario = new Horario();
            nuevoHorario.setIdTutor(idTutorSesion);
            nuevoHorario.setDiaSemana(cbDia.getValue());
            
            String inicio = cbHoraInicio.getValue() + ":" + cbMinutoInicio.getValue() + ":00";
            String fin = cbHoraFin.getValue() + ":" + cbMinutoFin.getValue() + ":00";
            
            nuevoHorario.setHoraInicio(Time.valueOf(inicio));
            nuevoHorario.setHoraFin(Time.valueOf(fin));

            HashMap<String, Object> respuesta = HorarioImp.registrar(nuevoHorario);
            
            if (!(boolean) respuesta.get("error")) {
                Utilidades.mostrarAlertaSimple("Éxito", (String) respuesta.get("mensaje"), Alert.AlertType.INFORMATION);
                cargarHorarios();
                limpiarFormulario();
            } else {
                Utilidades.mostrarAlertaSimple("Error", (String) respuesta.get("mensaje"), Alert.AlertType.ERROR);
            }
        }
    }

    @FXML
    private void clicEliminar(ActionEvent event) {
        Horario seleccionado = tvHorarios.getSelectionModel().getSelectedItem();
        if (seleccionado != null) {
            boolean confirma = Utilidades.mostrarAlertaConfirmacion("Confirmar", "Eliminar Horario", 
                    "¿Estás seguro de borrar el horario del " + seleccionado.getDiaSemana() + "?");
            
            if (confirma) {
                HashMap<String, Object> respuesta = HorarioImp.eliminar(seleccionado.getIdHorario());
                if (!(boolean) respuesta.get("error")) {
                    Utilidades.mostrarAlertaSimple("Eliminado", (String) respuesta.get("mensaje"), Alert.AlertType.INFORMATION);
                    cargarHorarios();
                } else {
                    Utilidades.mostrarAlertaSimple("Error", (String) respuesta.get("mensaje"), Alert.AlertType.ERROR);
                }
            }
        } else {
            Utilidades.mostrarAlertaSimple("Selección requerida", "Selecciona un horario de la tabla para eliminar.", Alert.AlertType.WARNING);
        }
    }

    private boolean validarCampos() {
        if (cbDia.getValue() == null || cbHoraInicio.getValue() == null || cbMinutoInicio.getValue() == null 
                || cbHoraFin.getValue() == null || cbMinutoFin.getValue() == null) {
            Utilidades.mostrarAlertaSimple("Campos vacíos", "Por favor llena todos los datos del horario.", Alert.AlertType.WARNING);
            return false;
        }
        return true;
    }
    
    private void limpiarFormulario(){
        cbDia.setValue(null);
        cbHoraInicio.setValue(null);
        cbMinutoInicio.setValue(null);
        cbHoraFin.setValue(null);
        cbMinutoFin.setValue(null);
    }
}
