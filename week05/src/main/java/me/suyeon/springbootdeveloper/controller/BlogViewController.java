package me.suyeon.springbootdeveloper.controller;

import me.suyeon.springbootdeveloper.domain.Article;
import me.suyeon.springbootdeveloper.dto.ArticleListViewResponse;
import me.suyeon.springbootdeveloper.dto.ArticleViewResponse;
import me.suyeon.springbootdeveloper.service.BlogService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@RequiredArgsConstructor
@Controller // JSON이 아니라 화면(HTML)을 응답
public class BlogViewController {

    private final BlogService blogService;

    // 글 목록 화면
    @GetMapping("/articles")
    public String getArticles(Model model) {
        List<ArticleListViewResponse> articles = blogService.findAll()
                .stream()
                .map(ArticleListViewResponse::new)
                .toList();
        model.addAttribute("articles", articles);

        return "articleList"; // templates/articleList.html
    }

    // 글 상세 화면
    @GetMapping("/articles/{id}")
    public String getArticle(@PathVariable Long id, Model model) {
        Article article = blogService.findById(id);
        model.addAttribute("article", new ArticleViewResponse(article));

        return "article";
    }
}
