package me.kimnayun.springboot.dto;

import me.kimnayun.springboot.domain.Article;

public class ArticleListViewResponse {

    private final Long id;
    private final String title;
    private final String content;


    public ArticleListViewResponse(Article article) {
        this.id = article.getId();
        this.title = article.getTitle();
        this.content = article.getContent();
    }
}
