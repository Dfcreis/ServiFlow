package ServiFlow.controller;


import ServiFlow.model.Cliente;
import ServiFlow.services.ClienteService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/Cliente")
@AllArgsConstructor
public class Controller {
    private final ClienteService service;


    @PostMapping
    public ResponseEntity<Cliente> salvar (@RequestBody Cliente cliente) {
       Cliente clienteSalvo = service.save(cliente);
        return ResponseEntity.status(HttpStatus.CREATED).body(cliente);
    }



}
