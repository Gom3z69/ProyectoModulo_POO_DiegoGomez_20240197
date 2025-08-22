package DiegoGomez_20240197.Services;

import DiegoGomez_20240197.Repositories.autorRepository;
import DiegoGomez_20240197.dto.autordto;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

@Service
@Data
public class autorService {

    @Autowired
    private autorRepository repository;

    public autorService(autorRepository repository) {
        this.repository = repository;
    }
    
    public autorService crear(autorService a) {
        return repository.save(a);
    }
    
    public List<autorRepository> listar() {
        return repository.findAll();
    }
    
    public autorService obtener(Long id) {
        return (autorService) repository.findById(id).orElse(null);
    }
    
    public autorService actualizar(Long id, autordto dto) {
        autorService existe = (autorService) repository.findById(id).orElse(null);
        if (existe != null) {
            existe.setNombre(dto.getNombre());
            existe.setApellido(dto.getApellido());
            existe.setNacionalidad(dto.getNacionalidad());
            existe.setFechaNacimiento(dto.getFechaNacimiento());
            return repository.save(existe);
        }
        return null;
    }

    private void setFechaNacimiento(Date fechaNacimiento) {
    }

    private void setNacionalidad(String nacionalidad) {
    }

    public void eliminar(Long id) {

    }

    private void setApellido(String apellido) {
    }

    private void setNombre(String nombre) {
    }
}
