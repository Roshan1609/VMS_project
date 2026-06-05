package com.eval.service;

import com.eval.exception.ResourceNotFoundException;
import com.eval.model.Author;
import com.eval.repository.AuthorRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class AuthorService {

    private final AuthorRepository authorRepository;

    public Author getById(int authorId) {
        return  authorRepository.findById(authorId)
                .orElseThrow(()->new ResourceNotFoundException("Invalid Author ID ...."));
    }
}
