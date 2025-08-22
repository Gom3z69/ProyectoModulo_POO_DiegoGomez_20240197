package DiegoGomez_20240197.Controller;

import DiegoGomez_20240197.Repositories.autorRepository;
import DiegoGomez_20240197.Services.autorService;
import DiegoGomez_20240197.dto.autordto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/usuarios")
public class autorController {

    @Autowired
    private autorService service;
    private autorRepository repository;

    public autorController(autorService service) {
        this.service = service;
    }

    //Creando variable
    DiegoGomez_20240197.Services.autorService u = null;

    //Crear
    @PostMapping
    public autorService crear(RequestBody autorService u) {
        return service.crear(u);
    }

    //Leer - todos
    @GetMapping
    public List<autorRepository> listar() {
        return service.listar();
    }

    //Leer - uno
    @GetMapping("/{id}")
    public autorService obtener(@PathVariable Long id) {
        return service.obtener(id);
    }

    //actualizar
    @GetMapping("/{id}")
    public autorService actualizar(@PathVariable Long id, @RequestBody autordto dto) {
        return service.actualizar(id, dto);
    }

    //eliminar
    @DeleteMapping("/{id}")
    public void eliminar(PathVariable Long id) {
        Long id;
        repository.deleteById(id);
    }
}
