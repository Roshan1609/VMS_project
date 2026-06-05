package com.eval.service;

import com.eval.dto.BookDto;
import com.eval.mapper.BookMapper;
import com.eval.model.Author;
import com.eval.model.Book;
import com.eval.repository.BookRepository;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class BookService {
    private final AuthorService authorService;
    private final BookRepository bookRepository;

    public void add(@Valid BookDto dto,int authorId) {

        //validation
        Author author=authorService.getById(authorId);

        //Map Dto to the book
        Book book= BookMapper.mapDtoToEntity(dto);

        //Attach author to the Book
        book.setAuthor(author);

        //save the book
        bookRepository.save(book);
    }
}
