package org.example.dgnl003.service;

import jakarta.transaction.Transactional;
import org.example.dgnl003.entity.KeyboardPart;
import org.example.dgnl003.repository.KeyboardRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

@Service
public class KeyboardPartService {
    @Autowired
    private KeyboardRepository repo;

    @Transactional
    public Page<KeyboardPart> getAll(int page) {
        return repo.findAll(PageRequest.of(page, 5));
    }

    public KeyboardPart save(KeyboardPart part) {
        return repo.save(part);
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }

    public KeyboardPart findById(Long id) {
        return repo.findById(id).orElse(null);
    }
}
