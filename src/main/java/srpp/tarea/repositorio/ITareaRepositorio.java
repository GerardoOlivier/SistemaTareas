package srpp.tarea.repositorio;

import org.springframework.data.jpa.repository.JpaRepository;
import srpp.tarea.modelo.Tarea;

/**
 *
 * @author srpp
 */
public interface ITareaRepositorio extends JpaRepository <Tarea, Integer>{
    
    
}
