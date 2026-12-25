package ServiFlow.controller;

import ServiFlow.model.Cliente;
import ServiFlow.model.Profissional;
import ServiFlow.services.ProfissionalServices;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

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
}
