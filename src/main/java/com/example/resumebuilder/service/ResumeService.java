package com.example.resumebuilder.service;

import com.example.resumebuilder.model.Resume;
import com.example.resumebuilder.repository.ResumeRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ResumeService {
	private final ResumeRepository repository;

	public ResumeService(ResumeRepository repository) {
		this.repository = repository;
	}

	public Resume create(Resume resume) {
		return repository.save(resume);
	}

	public List<Resume> findAll() {
		return repository.findAll();
	}

	public Optional<Resume> findById(Long id) {
		return repository.findById(id);
	}

	public Resume update(Long id, Resume input) {
		return repository.findById(id).map(r -> {
			r.setFullName(input.getFullName());
			r.setEmail(input.getEmail());
			r.setPhone(input.getPhone());
			r.setSummary(input.getSummary());
			r.setSkills(input.getSkills());
			return repository.save(r);
		}).orElse(null);
	}

	public void delete(Long id) {
		repository.deleteById(id);
	}
}
