package ServiFlow.services;

import ServiFlow.model.Profissional;
import ServiFlow.repository.ProfissionalRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ProfissionalServices {

    private final ProfissionalRepository repository;

    public Profissional salvar (Profissional profissional) {
       return repository.save(profissional);
    }

    public Profissional buscarPorId(UUID id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Profissicional nao encontrado!"));
    }

    public List<Profissional> buscarTodos() {
        return repository.findAll();
    }


    public void atualizar(UUID id, Profissional profissional) {
        Profissional encontrado = repository.findById(id)
                .orElseThrow(()-> new RuntimeException("Proficional nao encontrado!"));

        encontrado.setNome(profissional.getNome());
        encontrado.setEmail(profissional.getEmail());
        encontrado.setTelefone(profissional.getTelefone());
        encontrado.setTrabalhando(profissional.getTrabalhando());

        repository.save(encontrado);

    }

    public void deletar(Profissional profissional) {
        repository.delete(profissional);
    }

}
