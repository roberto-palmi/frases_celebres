package com.roberto.frases.controller;

import com.roberto.frases.dto.FraseDTO;
import com.roberto.frases.service.FraseService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/v1/frases")
@RequiredArgsConstructor
public class FraseController {

    private final FraseService fraseService;

    @GetMapping
    public ResponseEntity<Page<FraseDTO>> findAll(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        Pageable pageable = PageRequest.of(page, size);
        return ResponseEntity.ok(fraseService.findAll(pageable));
    }

    @GetMapping("/{id}")
    public ResponseEntity<FraseDTO> findById(@PathVariable Long id) {
        return ResponseEntity.ok(fraseService.findById(id));
    }

    @GetMapping("/dia")
    public ResponseEntity<FraseDTO> findFraseDelDia(@RequestParam(required = false) LocalDate fecha) {
        if (fecha != null) {
            return ResponseEntity.ok(fraseService.findFrasePorFecha(fecha));
        }
        return ResponseEntity.ok(fraseService.findFraseDelDia());
    }

    @GetMapping("/search")
    public ResponseEntity<List<FraseDTO>> search(@RequestParam String texto) {
        return ResponseEntity.ok(fraseService.search(texto));
    }

    @PostMapping
    public ResponseEntity<FraseDTO> create(@Valid @RequestBody FraseDTO fraseDTO) {
        return new ResponseEntity<>(fraseService.save(fraseDTO), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<FraseDTO> update(@PathVariable Long id, @Valid @RequestBody FraseDTO fraseDTO) {
        return ResponseEntity.ok(fraseService.update(id, fraseDTO));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        fraseService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
