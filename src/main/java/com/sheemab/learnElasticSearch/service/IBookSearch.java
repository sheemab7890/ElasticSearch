package com.sheemab.learnElasticSearch.service;

import com.sheemab.learnElasticSearch.model.Book;
import org.springframework.data.elasticsearch.core.SearchHit;
import reactor.core.publisher.Flux;

public interface IBookSearch {

    Flux<SearchHit<Book>> searchByTitleMatch(String text);
    Flux<SearchHit<Book>> searchByExactPhrase(String phrase);
    Flux<SearchHit<Book>> searchInTitleAndAuthor(String text);
    Flux<SearchHit<Book>> searchWithBoolean(String title, String author, String excludedStatus);
    Flux<SearchHit<Book>> searchByStatus(String status);
    Flux<SearchHit<Book>> searchByPriceRange(double minPrice, double maxPrice);
    Flux<SearchHit<Book>> searchByWildcard(String pattern);
    Flux<SearchHit<Book>> searchByFuzzyTitle(String typoText);
    Flux<SearchHit<Book>> searchByPrefix(String prefix);
}
