package ServiFlow.services;


import ServiFlow.model.Cliente;
import ServiFlow.repository.ClienteRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ClienteService {
    private final ClienteRepository repository;

    public Cliente save (Cliente cliente) {
       return repository.save(cliente);
    }


}
