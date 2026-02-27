package srpp.tarea;

import javafx.application.Application;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import srpp.tarea.presentacion.SistemaTareasFX;

@SpringBootApplication
public class TareaApplication {

	public static void main(String[] args) {
//		SpringApplication.run(TareaApplication.class, args);
                Application.launch(SistemaTareasFX.class,args);
	}

}
