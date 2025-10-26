package com.example.resumebuilder.controller;

import com.example.resumebuilder.model.Resume;
import com.example.resumebuilder.service.ResumeService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/resumes")
public class ResumeController {
	private final ResumeService service;

	public ResumeController(ResumeService service) {
		this.service = service;
	}

	@PostMapping
	public ResponseEntity<Resume> create(@RequestBody Resume resume) {
		Resume saved = service.create(resume);
		return ResponseEntity.created(URI.create("/api/resumes/" + saved.getId())).body(saved);
	}

	@GetMapping
	public List<Resume> all() {
		return service.findAll();
	}

	@GetMapping("/{id}")
	public ResponseEntity<Resume> getById(@PathVariable Long id) {
		return service.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
	}

	@PutMapping("/{id}")
	public ResponseEntity<Resume> update(@PathVariable Long id, @RequestBody Resume resume) {
		Resume updated = service.update(id, resume);
		if (updated == null)
			return ResponseEntity.notFound().build();
		return ResponseEntity.ok(updated);
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> delete(@PathVariable Long id) {
		service.delete(id);
		return ResponseEntity.noContent().build();
	}
}
