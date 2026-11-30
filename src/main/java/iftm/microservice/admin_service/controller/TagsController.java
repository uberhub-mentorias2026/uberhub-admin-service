package iftm.microservice.admin_service.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import iftm.microservice.admin_service.dto.AdminTagsDTO;
import iftm.microservice.admin_service.service.AdminTagsService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@CrossOrigin(origins = "*")
@RestController 
@RequestMapping("/admin") 
@RequiredArgsConstructor
public class TagsController {
    
    private final AdminTagsService adminTagsService;

    @GetMapping("/tags")
    public ResponseEntity<List<AdminTagsDTO>> listarTodos() {
        List<AdminTagsDTO> listaTags = adminTagsService.listarTodas();
        return ResponseEntity.ok(listaTags);
    }

    @PostMapping("/tags")
    public ResponseEntity<AdminTagsDTO> criar(@RequestBody @Valid AdminTagsDTO dto) {
        AdminTagsDTO tag = adminTagsService.criar(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(tag);
    }

    @PutMapping("/tags/{tagId}")
    public ResponseEntity<AdminTagsDTO> atualizar(
        @PathVariable String tagId,
        @RequestBody @Valid AdminTagsDTO dto) {
            AdminTagsDTO  atualizado = adminTagsService.atualizar(tagId, dto);
            return ResponseEntity.ok(atualizado);
    }

    @DeleteMapping("/tags/{tagId}")
    public ResponseEntity<Void> deletar(@PathVariable String tagId) {
        adminTagsService.deletar(tagId);
        return ResponseEntity.noContent().build();
    }
    
}
