package ServiFlow.services;

import ServiFlow.model.Profissional;
import ServiFlow.repository.ProfissionalRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ProfissionalServices {

    private final ProfissionalRepository repository;

    public Profissional salvar (Profissional profissional) {
       return repository.save(profissional);
    }

}
