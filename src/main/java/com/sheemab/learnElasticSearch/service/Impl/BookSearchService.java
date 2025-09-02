package com.sheemab.learnElasticSearch.service.Impl;

import co.elastic.clients.elasticsearch._types.query_dsl.BoolQuery;
import co.elastic.clients.elasticsearch._types.query_dsl.FuzzyQuery;
import co.elastic.clients.elasticsearch._types.query_dsl.MatchPhraseQuery;
import co.elastic.clients.elasticsearch._types.query_dsl.MatchQuery;
import co.elastic.clients.elasticsearch._types.query_dsl.MultiMatchQuery;
import co.elastic.clients.elasticsearch._types.query_dsl.Query;
import co.elastic.clients.elasticsearch._types.query_dsl.TermQuery;
import co.elastic.clients.elasticsearch._types.query_dsl.WildcardQuery;
import com.sheemab.learnElasticSearch.model.Book;
import com.sheemab.learnElasticSearch.service.IBookSearch;
import lombok.RequiredArgsConstructor;
import org.springframework.data.elasticsearch.client.elc.ReactiveElasticsearchTemplate;
import org.springframework.data.elasticsearch.core.SearchHit;
import org.springframework.data.elasticsearch.core.query.Criteria;
import org.springframework.data.elasticsearch.core.query.CriteriaQuery;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import org.springframework.data.elasticsearch.client.elc.NativeQuery;


@Service
@RequiredArgsConstructor
public class BookSearchService implements IBookSearch {

    private final ReactiveElasticsearchTemplate reactiveElasticsearchTemplate;

    // 1. Match Query - simple CriteriaQuery
    public Flux<SearchHit<Book>> searchByTitleMatch(String text) {
        Criteria criteria = Criteria.where("title").matches(text);
        CriteriaQuery query = new CriteriaQuery(criteria);
        return reactiveElasticsearchTemplate.search(query, Book.class);
    }

    // 2. Match Phrase Query
    public Flux<SearchHit<Book>> searchByExactPhrase(String phrase) {
        Query esQuery = Query.of(q -> q.matchPhrase(MatchPhraseQuery.of(mp -> mp.field("title").query(phrase))));
        // Wrap ES query in a Spring Data NativeQuery
        NativeQuery springQuery = NativeQuery.builder()
                .withQuery(esQuery)
                .build();

        return reactiveElasticsearchTemplate.search(springQuery, Book.class);
    }

    // 3. Multi-Match Query
    public Flux<SearchHit<Book>> searchInTitleAndAuthor(String text) {
        Query esQuery = Query.of(q -> q.multiMatch(MultiMatchQuery.of(mm -> mm
                .query(text)
                .fields("title", "author")
        )));
        // Wrap ES query in a Spring Data NativeQuery
        NativeQuery springQuery = NativeQuery.builder()
                .withQuery(esQuery)
                .build();

        return reactiveElasticsearchTemplate.search(springQuery, Book.class);
    }

    // 4. Boolean Query
    public Flux<SearchHit<Book>> searchWithBoolean(String title, String author, String excludedStatus) {
        Query esQuery = Query.of(q -> q.bool(BoolQuery.of(b -> b
                .must(m -> m.match(MatchQuery.of(mm -> mm.field("title").query(title))))
                .filter(f -> f.term(TermQuery.of(t -> t.field("author").value(author))))
                .mustNot(mn -> mn.term(TermQuery.of(t -> t.field("status").value(excludedStatus))))
        )));

        // Wrap ES query in a Spring Data NativeQuery
        NativeQuery springQuery = NativeQuery.builder()
                .withQuery(esQuery)
                .build();

        return reactiveElasticsearchTemplate.search(springQuery, Book.class);
    }

    // 5. Term Query - simple CriteriaQuery
    public Flux<SearchHit<Book>> searchByStatus(String status) {
        Criteria criteria = Criteria.where("status").is(status);
        CriteriaQuery query = new CriteriaQuery(criteria);
        return reactiveElasticsearchTemplate.search(query, Book.class);
    }

    // 6. Range Query - simple CriteriaQuery
    public Flux<SearchHit<Book>> searchByPriceRange(double minPrice, double maxPrice) {
        Criteria criteria = Criteria.where("price").between(minPrice, maxPrice);
        CriteriaQuery query = new CriteriaQuery(criteria);
        return reactiveElasticsearchTemplate.search(query, Book.class);
    }

    // 7. Wildcard Query
    public Flux<SearchHit<Book>> searchByWildcard(String pattern) {
        Query esQuery = Query.of(q -> q.wildcard(WildcardQuery.of(w -> w.field("title").value(pattern))));
        // Wrap ES query in a Spring Data NativeQuery
        NativeQuery springQuery = NativeQuery.builder()
                .withQuery(esQuery)
                .build();

        return reactiveElasticsearchTemplate.search(springQuery, Book.class);
    }

    // 8. Fuzzy Query
    public Flux<SearchHit<Book>> searchByFuzzyTitle(String typoText) {
        Query esQuery = Query.of(q -> q.fuzzy(FuzzyQuery.of(f -> f
                .field("title")
                .value(typoText)
                .fuzziness("AUTO")
        )));
        // Wrap ES query in a Spring Data NativeQuery
        NativeQuery springQuery = NativeQuery.builder()
                .withQuery(esQuery)
                .build();

        return reactiveElasticsearchTemplate.search(springQuery, Book.class);
    }

    // 9. Prefix Query - simple CriteriaQuery
    public Flux<SearchHit<Book>> searchByPrefix(String prefix) {
        Criteria criteria = Criteria.where("title").startsWith(prefix);
        CriteriaQuery query = new CriteriaQuery(criteria);
        return reactiveElasticsearchTemplate.search(query, Book.class);
    }
}

