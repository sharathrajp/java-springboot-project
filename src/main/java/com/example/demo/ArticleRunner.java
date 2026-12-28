package com.example.demo;

import com.example.demo.entity.Article;
import com.example.demo.repository.ArticleRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class ArticleRunner implements CommandLineRunner {

    private final ArticleRepository articleRepository;

    public ArticleRunner(ArticleRepository articleRepository) {
        this.articleRepository = articleRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        Article article = articleRepository.save(new Article("JPA Auditing", "Initial content"));

        Thread.sleep(1000);

        article.setContent("Updated content");
        articleRepository.save(article);

        Article saved = articleRepository.findById(article.getId()).orElseThrow();

        System.out.println("Created at: " + saved.getCreatedAt());
        System.out.println("Updated at: " + saved.getUpdatedAt());
    }
}