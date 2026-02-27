
package srpp.tarea.presentacion;

import java.io.IOException;
import javafx.application.Application;
import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.context.ConfigurableApplicationContext;
import srpp.tarea.TareaApplication;

/**
 *
 * @author srpp
 */
public class SistemaTareasFX extends Application {

    private ConfigurableApplicationContext applicationContext;
    
    @Override
    public void init(){
        this.applicationContext= new  SpringApplicationBuilder(TareaApplication.class).run();
    }
    
    
    @Override
    public void start(Stage stage) throws Exception {
        FXMLLoader loader= new 
        FXMLLoader(TareaApplication.class.getResource("/templates/index.fxml"));
        loader.setControllerFactory(applicationContext::getBean);
        Scene escena= new Scene(loader.load());
        stage.setScene(escena);
        stage.show();
    }
    
    @Override
    public void stop(){
        applicationContext.close();
        Platform.exit();
    }

    /**
     * @param args the command line arguments
     */
//    public static void main(String[] args) {
//        launch(args);
//    }
    
}
