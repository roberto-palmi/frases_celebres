package com.roberto.frases.controller;

import com.roberto.frases.dto.AutorDTO;
import com.roberto.frases.dto.FraseDTO;
import com.roberto.frases.service.AutorService;
import com.roberto.frases.service.FraseService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/v1/autores")
@RequiredArgsConstructor
public class AutorController {

    private final AutorService autorService;
    private final FraseService fraseService;

    @GetMapping
    public ResponseEntity<Page<AutorDTO>> findAll(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        Pageable pageable = PageRequest.of(page, size);
        return ResponseEntity.ok(autorService.findAll(pageable));
    }

    @GetMapping("/{id}")
    public ResponseEntity<AutorDTO> findById(@PathVariable Long id) {
        return ResponseEntity.ok(autorService.findById(id));
    }

    @GetMapping("/{id}/frases")
    public ResponseEntity<List<FraseDTO>> findFrasesByAutor(@PathVariable Long id) {
        // First check if author exists
        autorService.findById(id);
        return ResponseEntity.ok(fraseService.findByAutor(id));
    }

    @PostMapping
    public ResponseEntity<AutorDTO> create(@Valid @RequestBody AutorDTO autorDTO) {
        return new ResponseEntity<>(autorService.save(autorDTO), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<AutorDTO> update(@PathVariable Long id, @Valid @RequestBody AutorDTO autorDTO) {
        return ResponseEntity.ok(autorService.update(id, autorDTO));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        autorService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
