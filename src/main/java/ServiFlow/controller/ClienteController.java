package ServiFlow.controller;


import ServiFlow.model.Cliente;
import ServiFlow.services.ClienteService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;


@RestController
@RequestMapping("/Cliente")
@AllArgsConstructor
public class ClienteController {

    private final ClienteService service;

    @PostMapping
    public ResponseEntity<Cliente> salvar (@RequestBody Cliente cliente) {
       Cliente clienteSalvo = service.save(cliente);
        return ResponseEntity.status(HttpStatus.CREATED).body(cliente);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Cliente> buscarPorId (@PathVariable("id") String id) {
        UUID idCliente = UUID.fromString(id);
        Cliente clienteEncontrado = service.buscarPorId(idCliente);
        return ResponseEntity.status(HttpStatus.OK).body(clienteEncontrado);
    }

    @GetMapping
    public ResponseEntity<List<Cliente>> buscarTodosOrdenadamente() {

        List<Cliente> clientes = service.buscarTodosOrdernadamente();
        return ResponseEntity.status(HttpStatus.OK).body(clientes);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Void> atualizar (@PathVariable("id") String id,
                                           @RequestBody Cliente novosDados) {

        Cliente encontrado = service.buscarPorId(UUID.fromString(id));
        service.atualizar(encontrado.getId(), novosDados);

        return ResponseEntity.status(HttpStatus.ACCEPTED).build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable("id") String id){
        Cliente clienteEncontrado = service.buscarPorId(UUID.fromString(id));
        service.deletar(clienteEncontrado);

        return ResponseEntity.noContent().build();
    }



}
