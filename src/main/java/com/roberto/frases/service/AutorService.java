package com.roberto.frases.service;

import com.roberto.frases.dto.AutorDTO;
import com.roberto.frases.model.Autor;
import com.roberto.frases.repository.AutorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class AutorService {

    private final AutorRepository autorRepository;

    @Transactional(readOnly = true)
    public Page<AutorDTO> findAll(Pageable pageable) {
        return autorRepository.findAll(pageable).map(this::mapToDTO);
    }

    @Transactional(readOnly = true)
    public AutorDTO findById(Long id) {
        Autor autor = autorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Autor no encontrado"));
        return mapToDTO(autor);
    }

    @Transactional
    public AutorDTO save(AutorDTO autorDTO) {
        Autor autor = new Autor();
        autor.setNombre(autorDTO.getNombre());
        autor.setBirthYear(autorDTO.getBirthYear());
        autor.setDeathYear(autorDTO.getDeathYear());
        autor.setProfession(autorDTO.getProfession());

        Autor savedAutor = autorRepository.save(autor);
        return mapToDTO(savedAutor);
    }

    @Transactional
    public AutorDTO update(Long id, AutorDTO autorDTO) {
        Autor autor = autorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Autor no encontrado"));

        autor.setNombre(autorDTO.getNombre());
        autor.setBirthYear(autorDTO.getBirthYear());
        autor.setDeathYear(autorDTO.getDeathYear());
        autor.setProfession(autorDTO.getProfession());

        Autor updatedAutor = autorRepository.save(autor);
        return mapToDTO(updatedAutor);
    }

    @Transactional
    public void delete(Long id) {
        if (!autorRepository.existsById(id)) {
            throw new RuntimeException("Autor no encontrado");
        }
        autorRepository.deleteById(id);
    }

    public AutorDTO mapToDTO(Autor autor) {
        return new AutorDTO(
                autor.getId(),
                autor.getNombre(),
                autor.getBirthYear(),
                autor.getDeathYear(),
                autor.getProfession());
    }
}
