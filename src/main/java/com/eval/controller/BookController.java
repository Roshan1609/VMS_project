package com.eval.controller;

import com.eval.dto.BookDto;
import com.eval.service.BookService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@AllArgsConstructor
@RequestMapping("/api/book")
public class BookController {

    private final BookService bookService;

    @PostMapping("/add/{authorId}")
    public void add(@Valid @RequestBody BookDto dto,
                    @PathVariable int authorId)
    {
        bookService.add(dto,authorId);
    }
}
