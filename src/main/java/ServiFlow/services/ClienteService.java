package ServiFlow.services;


import ServiFlow.model.Cliente;
import ServiFlow.repository.ClienteRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ClienteService {
    private final ClienteRepository repository;

    public Cliente save (Cliente cliente) {
       return repository.save(cliente);
    }

    public Cliente buscarPorId (UUID id) {
        return repository.findById(id).orElseThrow(() -> new RuntimeException("Cliente não encontrado"));
    }

    public List<Cliente> buscarTodosOrdernadamente () {
        return repository.findAllByOrderByNomeAsc();
    }


}
