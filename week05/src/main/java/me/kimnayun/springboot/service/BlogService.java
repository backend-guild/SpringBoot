package me.kimnayun.springboot.service;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import me.kimnayun.springboot.domain.Article;
import me.kimnayun.springboot.dto.AddArticleRequest;
import me.kimnayun.springboot.dto.UpdateArticleRequest;
import me.kimnayun.springboot.global.exception.ArticleErrorCode;
import me.kimnayun.springboot.global.exception.GeneralException;
import me.kimnayun.springboot.repository.BlogRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@RequiredArgsConstructor // final이 붙거나 @NotNull이 붙은 필드의 생성자 추가
@Service // 빈으로 등록
public class BlogService {
    
    private final BlogRepository blogRepository;
    
    // 블로그 글 추가 메서드
    public Article save(AddArticleRequest request) {
        return blogRepository.save(request.toEntity());
    }

    public List<Article> findAll() {
        return blogRepository.findAll();
    }

    public Article findById(long id) {
        return blogRepository.findById(id)
                .orElseThrow(() -> new GeneralException(ArticleErrorCode.ARTICLE_NOT_FOUND));
    }

    // 블로그 글 삭제 메서드
    public void delete(long id) {
        Article article = findById(id);
        blogRepository.delete(article);
    }

    @Transactional
    public Article update(long id, UpdateArticleRequest request) {
        Article article = findById(id);

        article.update(request.getTitle(), request.getContent());

        return article;
    }
}
