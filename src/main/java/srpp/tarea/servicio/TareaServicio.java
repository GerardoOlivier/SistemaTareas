
package srpp.tarea.servicio;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import srpp.tarea.modelo.Tarea;
import srpp.tarea.repositorio.ITareaRepositorio;

/**
 *
 * @author srpp
 */
@Service
public class TareaServicio implements ITareaServicio{
    
    @Autowired
    private ITareaRepositorio tareaRepositorio;

    @Override
    public List<Tarea> listarTarea() {
        return tareaRepositorio.findAll();
    }

    @Override
    public void agregarTarea(Tarea tarea) {
        tareaRepositorio.save(tarea);
    }

    @Override
    public void eliminarTarea(Tarea tarea) {
        tareaRepositorio.delete(tarea);
    }

    @Override
    public Tarea buscarTareaId(Integer idTarea) {
        Tarea tarea=tareaRepositorio.findById(idTarea).orElse(null);
        return tarea;
    }
    
}
