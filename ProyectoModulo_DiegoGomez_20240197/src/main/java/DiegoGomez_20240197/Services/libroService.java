package DiegoGomez_20240197.Services;

import DiegoGomez_20240197.Repositories.autorRepository;
import DiegoGomez_20240197.Repositories.libroRepository;
import DiegoGomez_20240197.dto.libroDTO;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

@Service
@Data
public class libroService {

    @Autowired
    private autorRepository repository;

    public libroService(libroRepository repository) {
        this.repository = (autorRepository) repository;
    }

    public libroService crear(libroService l) {
        return repository.save(l);
    }

    public List<autorRepository> listar() {
        return repository.findAll();
    }

    public libroService obtener(Long id) {
        return (libroService) repository.findById(id).orElse(null);
    }

    public libroService actualizar(Long id, libroDTO dto) {
        libroService existe = (libroService) repository.findById(id).orElse(null);
        if (existe != null) {
            existe.setTitulo(dto.getTitulo());
            existe.setIsbn(dto.getIsbn());
            existe.setAñoPublicacion(dto.getAñoPublicacion());
            existe.setGenero(dto.getGenero());
            existe.setAutorId(dto.getAutorId());
            return repository.save(existe);
        }
        return null;
    }

    private void setAutorId(int autorId) {
    }

    private void setGenero(Date genero) {
    }

    private void setAñoPublicacion(String añoPublicacion) {
    }

    private void setIsbn(String isbn) {
    }

    private void setTitulo(String titulo) {
        
    }

    public void eliminar(Long id) {
        repository.deleteById(id);
    }


    public List<libroRepository> listarr() {
        return null;
    }
}
