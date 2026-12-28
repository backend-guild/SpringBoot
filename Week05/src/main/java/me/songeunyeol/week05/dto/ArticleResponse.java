package me.songeunyeol.week05.dto;

import lombok.Getter;
import me.songeunyeol.week05.domain.Article;

@Getter
public class ArticleResponse {

    private final String title;
    private final String content;

    public ArticleResponse(Article article) {
        this.title = article.getTitle();
        this.content = article.getContent();
    }
}
