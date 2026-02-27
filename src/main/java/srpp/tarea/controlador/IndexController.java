package srpp.tarea.controlador;

import java.net.URL;
import java.util.ResourceBundle;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.SelectionMode;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import srpp.tarea.modelo.Tarea;
import srpp.tarea.servicio.TareaServicio;

/**
 * FXML Controller class
 *
 * @author srpp
 */
@Component
public class IndexController implements Initializable {
    
    private static final Logger logger= LoggerFactory.getLogger(IndexController.class);
    @Autowired
    private TareaServicio tareaServicio;
    /**
     * Initializes the controller class.
     */
    @FXML
    private TableView<Tarea> tareaTabla;
    @FXML
    private TableColumn<Tarea,Integer> idColumna;
    @FXML
    private TableColumn<Tarea,String> tareaColumna;
    @FXML
    private TableColumn<Tarea,String> responsableColumna;
    @FXML
    private TableColumn<Tarea,String> estatusColumna;
    @FXML
    private TextField tareaTexto;
    @FXML
    private TextField responsableTexto;
    @FXML
    private TextField estatusTexto;
    
    private final ObservableList<Tarea> tareaLista=FXCollections.observableArrayList();
    
    private Integer idTareaInterna;
    
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        tareaTabla.getSelectionModel().setSelectionMode(SelectionMode.SINGLE);
        configurarColumnas();
        listarTareas();
    }        

    private void configurarColumnas() {
        this.idColumna.setCellValueFactory(new PropertyValueFactory<>("idTarea"));
        this.tareaColumna.setCellValueFactory(new PropertyValueFactory<>("nombreTarea"));
        this.responsableColumna.setCellValueFactory(new PropertyValueFactory<>("responsable"));
        this.estatusColumna.setCellValueFactory(new PropertyValueFactory<>("estatus"));
    }

    private void listarTareas() {
        logger.info("Ejecutando Listando Tareas");
        tareaLista.clear();
        tareaLista.addAll(tareaServicio.listarTarea());
        tareaTabla.setItems(tareaLista);
    }
    
    public void agregarTarea(){
        
        if(this.tareaTexto.getText().isBlank()){
            mostrarMensaje("Error Validacion", "Debe proporcionar una tarea");
            this.tareaTexto.requestFocus();
            return;
        }else{
            var tarea= new Tarea();
            recolectarDatosFormulario(tarea);
            tarea.setIdTarea(null);
            tareaServicio.agregarTarea(tarea);
            mostrarMensaje("Información", "Tarea Agregda");
            limpiarFormulario();
            listarTareas();

        }
    }

    private void mostrarMensaje(String titulo,String mensaje) {
        Alert alerta= new Alert(Alert.AlertType.INFORMATION);
        alerta.setTitle(titulo);
        alerta.setHeaderText(null);
        alerta.setContentText(mensaje);
        alerta.showAndWait();
    }

    private void recolectarDatosFormulario(Tarea tarea) {
        if (idTareaInterna!=null) {
            tarea.setIdTarea(idTareaInterna);
        }
        tarea.setNombreTarea(tareaTexto.getText());
        tarea.setResponsable(responsableTexto.getText());
        tarea.setEstatus(estatusTexto.getText());
    }

    public void limpiarFormulario() {
        idTareaInterna=null;
        this.tareaTexto.clear();
        this.responsableTexto.clear();
        this.estatusTexto.clear();
    }
    
    public void cargarTareaFormulario(){
        var tarea = tareaTabla.getSelectionModel().getSelectedItem();
        if(tarea!=null){
            this.idTareaInterna= tarea.getIdTarea();
            tareaTexto.setText(tarea.getNombreTarea());
            responsableTexto.setText(tarea.getResponsable());
            estatusTexto.setText(tarea.getEstatus());
        }
    }
    
    public void modificarTarea(){
        if(idTareaInterna==null){
            mostrarMensaje("Informacion", "Debe seleccionar una tarea");
            return;
        }
        if (tareaTexto.getText().isBlank()) {
            mostrarMensaje("Error Validacion", "Debe proporcionar una tarea");
            tareaTexto.requestFocus();
            return;
        }
        var tarea= new Tarea();
        recolectarDatosFormulario(tarea);
        tareaServicio.agregarTarea(tarea);
        mostrarMensaje("Informacion", "Tarea modificada");
        limpiarFormulario();
        listarTareas();
    }
    
    public void eliminarTarea(){
        var tarea= tareaTabla.getSelectionModel().getSelectedItem();
        if(tarea!=null){
            logger.info("Reistro a eliminar: "+tarea.toString());
            tareaServicio.eliminarTarea(tarea);
            mostrarMensaje("Informacion", "Tarea Eliminada: "+tarea.getIdTarea());            
            limpiarFormulario();
            listarTareas();
        }else{
            mostrarMensaje("Error", "No se ha seleccionado ninguna tarea");            
        }        
    }
    
    
}
