package com.roberto.frases.service;

import com.roberto.frases.dto.FraseDTO;
import com.roberto.frases.model.Autor;
import com.roberto.frases.model.Categoria;
import com.roberto.frases.model.Frase;
import com.roberto.frases.repository.AutorRepository;
import com.roberto.frases.repository.CategoriaRepository;
import com.roberto.frases.repository.FraseRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class FraseService {

    private final FraseRepository fraseRepository;
    private final AutorRepository autorRepository;
    private final CategoriaRepository categoriaRepository;

    @Transactional(readOnly = true)
    public Page<FraseDTO> findAll(Pageable pageable) {
        return fraseRepository.findAll(pageable).map(this::mapToDTO);
    }

    @Transactional
    public FraseDTO findById(Long id) {
        Frase frase = fraseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Frase no encontrada"));

        frase.setVisualizaciones(frase.getVisualizaciones() + 1);
        fraseRepository.save(frase);

        return mapToDTO(frase);
    }

    @Transactional(readOnly = true)
    public FraseDTO findFraseDelDia() {
        return fraseRepository.findFraseDelDia(LocalDate.now())
                .map(this::mapToDTO)
                .orElseThrow(() -> new RuntimeException("No hay frase programada para el día de hoy"));
    }

    @Transactional(readOnly = true)
    public FraseDTO findFrasePorFecha(LocalDate fecha) {
        return fraseRepository.findFraseDelDia(fecha)
                .map(this::mapToDTO)
                .orElseThrow(() -> new RuntimeException("No hay frase programada para la fecha " + fecha));
    }

    @Transactional
    public FraseDTO save(FraseDTO fraseDTO) {
        Frase frase = new Frase();
        frase.setTexto(fraseDTO.getTexto());
        frase.setFechaProgramada(fraseDTO.getFechaProgramada());
        frase.setVisualizaciones(0L);

        mapRelations(frase, fraseDTO);

        Frase savedFrase = fraseRepository.save(frase);
        return mapToDTO(savedFrase);
    }

    @Transactional
    public FraseDTO update(Long id, FraseDTO fraseDTO) {
        Frase frase = fraseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Frase no encontrada"));

        frase.setTexto(fraseDTO.getTexto());
        frase.setFechaProgramada(fraseDTO.getFechaProgramada());

        mapRelations(frase, fraseDTO);

        Frase updatedFrase = fraseRepository.save(frase);
        return mapToDTO(updatedFrase);
    }

    private void mapRelations(Frase frase, FraseDTO fraseDTO) {
        Autor autor = autorRepository.findById(fraseDTO.getAutorId())
                .orElseThrow(() -> new RuntimeException("Autor no encontrado"));
        frase.setAutor(autor);

        Categoria categoria = categoriaRepository.findById(fraseDTO.getCategoriaId())
                .orElseThrow(() -> new RuntimeException("Categoría no encontrada"));
        frase.setCategoria(categoria);
    }

    @Transactional
    public void delete(Long id) {
        if (!fraseRepository.existsById(id)) {
            throw new RuntimeException("Frase no encontrada");
        }
        fraseRepository.deleteById(id);
    }

    @Transactional(readOnly = true)
    public List<FraseDTO> search(String texto) {
        return fraseRepository.findByTextoContainingIgnoreCase(texto).stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<FraseDTO> findByAutor(Long autorId) {
        return fraseRepository.findByAutorId(autorId).stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<FraseDTO> findByCategoria(Long categoriaId) {
        return fraseRepository.findByCategoriaId(categoriaId).stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    private FraseDTO mapToDTO(Frase frase) {
        return new FraseDTO(
                frase.getId(),
                frase.getTexto(),
                frase.getFechaProgramada(),
                frase.getAutor().getId(),
                frase.getAutor().getNombre(),
                frase.getCategoria().getId(),
                frase.getCategoria().getNombre(),
                frase.getVisualizaciones());
    }
}
