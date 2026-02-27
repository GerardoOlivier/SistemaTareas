package srpp.tarea.servicio;

import java.util.List;
import srpp.tarea.modelo.Tarea;

/**
 *
 * @author srpp
 */
public interface ITareaServicio {
    
    public List<Tarea> listarTarea();
    
    public void agregarTarea(Tarea tarea);
    
    public void eliminarTarea(Tarea tarea);
    
    public Tarea buscarTareaId(Integer idTarea);
}
