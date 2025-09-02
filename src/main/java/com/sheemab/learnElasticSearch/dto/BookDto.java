package com.sheemab.learnElasticSearch.dto;

import com.sheemab.learnElasticSearch.Enums.BookStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class BookDto {

    private String id;
    private String title;
    private String author;
    private double price;
    private BookStatus status; // published, draft
}
