package DiegoGomez_20240197.Controller;

import DiegoGomez_20240197.Repositories.autorRepository;
import DiegoGomez_20240197.Repositories.libroRepository;
import DiegoGomez_20240197.Services.autorService;
import DiegoGomez_20240197.Services.libroService;
import DiegoGomez_20240197.dto.autordto;
import DiegoGomez_20240197.dto.libroDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/usuarios")
public class libroController {

    @Autowired
    private libroService service;
    private libroRepository repository;

    public libroController(libroService service) {
        this.service = service;
    }

    //Creando variable
    DiegoGomez_20240197.Services.libroService i = null;

    //Crear
    @PostMapping
    public libroService crear(RequestBody libroService i) {
        return service.crear(i);
    }

    //Leer - todos
    @GetMapping
    public List<libroRepository> listar() {
        return service.listarr();
    }

    //Leer - uno
    @GetMapping("/{id}")
    public libroService obtener(@PathVariable Long id) {
        return service.obtener(id);
    }

    //actualizar
    @GetMapping("/{id}")
    public libroService actualizar(@PathVariable Long id, @RequestBody libroDTO dto) {
        return service.actualizar(id, dto);
    }

    //eliminar
    @DeleteMapping("/{id}")
    public void eliminar(PathVariable Long id) {
        Long id;
        repository.deleteById(id);
    }
}
