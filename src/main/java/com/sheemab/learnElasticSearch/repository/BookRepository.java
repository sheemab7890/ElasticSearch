package com.sheemab.learnElasticSearch.repository;

import com.sheemab.learnElasticSearch.model.Book;
import org.springframework.data.elasticsearch.repository.ReactiveElasticsearchRepository;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;

@Repository
public interface BookRepository extends ReactiveElasticsearchRepository<Book, String> {

    Flux<Book> findByStatus(String status); // simple reactive derived query
}

