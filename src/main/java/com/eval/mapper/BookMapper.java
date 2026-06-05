package com.eval.mapper;

import com.eval.dto.BookDto;
import com.eval.model.Book;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@AllArgsConstructor
public class BookMapper {
    public static Book mapDtoToEntity(@Valid BookDto dto) {
        Book book=new Book();
        book.setTitle(dto.title());
        book.setSummary(dto.summary());
        return book;
    }
}
