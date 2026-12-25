package ServiFlow.controller;

import ServiFlow.model.Profissional;
import ServiFlow.services.ProfissionalServices;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/Profissional")
@RequiredArgsConstructor
public class ProfissionalController {

    private final ProfissionalServices services;


    @PostMapping
    public ResponseEntity<Profissional> salvar(@RequestBody Profissional profissional){

       Profissional profissionalCadastrado = services.salvar(profissional);
        return ResponseEntity.status(HttpStatus.CREATED).body(profissionalCadastrado);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Profissional> buscarPorId(@PathVariable("id") String id) {
        Profissional encontrado = services.buscarPorId(UUID.fromString(id));

        return ResponseEntity.status(HttpStatus.OK).body(encontrado);
    }

    @GetMapping
    public ResponseEntity<List<Profissional>> buscarTodos() {
        List<Profissional> lista = services.buscarTodos();
        return ResponseEntity.status(HttpStatus.OK).body(lista);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Void> atualizar(@PathVariable("id") String id,
                                          @RequestBody Profissional profissional) {

        Profissional profissionalEncontrado = services.buscarPorId(UUID.fromString(id));

        services.atualizar(profissionalEncontrado.getId(), profissional);

        return ResponseEntity.noContent().build();

    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable("id") String id) {
        Profissional profissionalEncontrado = services.buscarPorId(UUID.fromString(id));
        services.deletar(profissionalEncontrado);
        return ResponseEntity.noContent().build();
    }
}
