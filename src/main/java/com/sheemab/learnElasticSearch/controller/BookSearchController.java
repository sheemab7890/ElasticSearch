package com.sheemab.learnElasticSearch.controller;


import com.sheemab.learnElasticSearch.model.Book;
import com.sheemab.learnElasticSearch.service.Impl.BookSearchService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import org.springframework.data.elasticsearch.core.SearchHit;

@RestController
@RequestMapping("/api/books")
@RequiredArgsConstructor
@Tag(name = "Book Search", description = "Endpoints for searching books in Elasticsearch")
public class BookSearchController {

    private final BookSearchService bookSearchService;


    @GetMapping("/search/match")
    @Operation(summary = "Search books by matching title",
            description = "Performs a simple match query on book titles")
    public Flux<SearchHit<com.sheemab.learnElasticSearch.model.Book>> searchByTitleMatch(
            @Parameter(description = "Text to match in the book title", required = true)
            @RequestParam String text) {
        return bookSearchService.searchByTitleMatch(text);
    }

    @GetMapping("/search/phrase")
    @Operation(summary = "Search books by exact title phrase",
            description = "Performs a match phrase query on book titles")
    public Flux<SearchHit<Book>> searchByExactPhrase(
            @Parameter(description = "Exact phrase to match in the title", required = true)
            @RequestParam String phrase) {
        return bookSearchService.searchByExactPhrase(phrase);
    }

    @GetMapping("/search/multifield")
    @Operation(summary = "Search books by title or author",
            description = "Performs a multi-match query on title and author fields")
    public Flux<SearchHit<Book>> searchInTitleAndAuthor(
            @Parameter(description = "Text to search in title or author", required = true)
            @RequestParam String text) {
        return bookSearchService.searchInTitleAndAuthor(text);
    }

    @GetMapping("/search/boolean")
    @Operation(summary = "Search books using boolean query",
            description = "Combines title, author, and excluded status in a boolean query")
    public Flux<SearchHit<Book>> searchWithBoolean(
            @Parameter(description = "Title to match", required = true) @RequestParam String title,
            @Parameter(description = "Author to filter", required = true) @RequestParam String author,
            @Parameter(description = "Status to exclude", required = true) @RequestParam String excludedStatus) {
        return bookSearchService.searchWithBoolean(title, author, excludedStatus);
    }

    @GetMapping("/search/status")
    @Operation(summary = "Search books by status",
            description = "Search books filtered by status using term query")
    public Flux<SearchHit<Book>> searchByStatus(
            @Parameter(description = "Status of the book", required = true)
            @RequestParam String status) {
        return bookSearchService.searchByStatus(status);
    }

    @GetMapping("/search/price-range")
    @Operation(summary = "Search books by price range",
            description = "Finds books whose price falls between minPrice and maxPrice")
    public Flux<SearchHit<Book>> searchByPriceRange(
            @Parameter(description = "Minimum price", required = true) @RequestParam double minPrice,
            @Parameter(description = "Maximum price", required = true) @RequestParam double maxPrice) {
        return bookSearchService.searchByPriceRange(minPrice, maxPrice);
    }

    @GetMapping("/search/wildcard")
    @Operation(summary = "Search books by wildcard",
            description = "Performs a wildcard search on book titles")
    public Flux<SearchHit<Book>> searchByWildcard(
            @Parameter(description = "Wildcard pattern for title", required = true)
            @RequestParam String pattern) {
        return bookSearchService.searchByWildcard(pattern);
    }

    @GetMapping("/search/fuzzy")
    @Operation(summary = "Search books by fuzzy title",
            description = "Performs a fuzzy search allowing typos in the title")
    public Flux<SearchHit<com.sheemab.learnElasticSearch.model.Book>> searchByFuzzyTitle(
            @Parameter(description = "Text with possible typos", required = true)
            @RequestParam String typoText) {
        return bookSearchService.searchByFuzzyTitle(typoText);
    }

    @GetMapping("/search/prefix")
    @Operation(summary = "Search books by title prefix",
            description = "Finds books whose title starts with the given prefix")
    public Flux<SearchHit<Book>> searchByPrefix(
            @Parameter(description = "Prefix for the book title", required = true)
            @RequestParam String prefix) {
        return bookSearchService.searchByPrefix(prefix);
    }
}

