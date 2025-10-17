package org.serratec.trabalho01.service;

import org.serratec.trabalho01.domain.Livro;
import org.serratec.trabalho01.repository.LivroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class LivroService {

    @Autowired
    private LivroRepository repository;

    public List<Livro> findAll() {
        return repository.findAll();
    }

    public Optional<Livro> findById(Long id) {
        return repository.findById(id);
    }

    public Livro create(Livro livro) {
        return repository.save(livro);
    }

    public Optional<Livro> update(Long id, Livro updatedBook) {
        Optional<Livro> existingBook = repository.findById(id);

        if (existingBook.isPresent()) {
            updatedBook.setId(id);
            repository.save(updatedBook);
            return Optional.of(updatedBook);
        } else {
            return Optional.empty();
        }
    }

    public boolean delete(Long id) {
        if (repository.existsById(id)) {
            repository.deleteById(id);
            return true;
        }
        return false;
    }
}
