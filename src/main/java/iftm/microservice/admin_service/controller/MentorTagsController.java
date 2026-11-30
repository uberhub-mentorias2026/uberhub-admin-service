package iftm.microservice.admin_service.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import iftm.microservice.admin_service.dto.AdminMentorTagsDTO;
import iftm.microservice.admin_service.service.AdminMentorTagsService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/admin")
@RequiredArgsConstructor
public class MentorTagsController {

    private final AdminMentorTagsService adminMentorTagsService;

    @GetMapping("/mentors/{mentorId}/tags")
    public ResponseEntity<List<AdminMentorTagsDTO>> listarPorMentor(@PathVariable Long mentorId) {
        List<AdminMentorTagsDTO> lista = adminMentorTagsService.listarPorMentor(mentorId);
        return ResponseEntity.ok(lista);
    }

    @GetMapping("/tags/{tagId}/mentors")
    public ResponseEntity<List<AdminMentorTagsDTO>> listarPorTag(@PathVariable Long tagId) {
        List<AdminMentorTagsDTO> lista = adminMentorTagsService.listarPorTag(tagId);
        return ResponseEntity.ok(lista);
    }

    @PostMapping("/mentor-tags")
    public ResponseEntity<AdminMentorTagsDTO> vincular(@RequestBody @Valid AdminMentorTagsDTO dto) {
        AdminMentorTagsDTO vinculado = adminMentorTagsService.vincular(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(vinculado);
    }

    @DeleteMapping("/mentors/{mentorId}/tags/{tagId}")
    public ResponseEntity<Void> desvincular(
            @PathVariable Long mentorId,
            @PathVariable Long tagId) {
        adminMentorTagsService.desvincular(mentorId, tagId);
        return ResponseEntity.noContent().build();
    }
    
}