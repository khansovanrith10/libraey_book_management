package com.example.demo.librarymanagement.dto;


import org.antlr.v4.runtime.misc.NotNull;

import java.util.Date;

public record BookRequest(
        @NotNull()
        String title,
        @NotNull()
        String author,
        @NotNull()
        String isbn,
        @NotNull()
        String category,
        @NotNull()
        Date ceateAt,
        @NotNull()
        Integer stock
) {
}
