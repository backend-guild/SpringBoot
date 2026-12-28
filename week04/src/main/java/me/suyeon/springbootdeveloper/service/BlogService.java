package me.suyeon.springbootdeveloper.service;

import me.suyeon.springbootdeveloper.domain.Article;
import me.suyeon.springbootdeveloper.dto.AddArticleRequest;
import me.suyeon.springbootdeveloper.dto.UpdateArticleRequest;
import me.suyeon.springbootdeveloper.repository.BlogRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@RequiredArgsConstructor // final 필드를 받는 생성자를 만들어 의존성 주입
@Service
public class BlogService {

    private final BlogRepository blogRepository;

    // 글 추가
    public Article save(AddArticleRequest request) {
        return blogRepository.save(request.toEntity());
    }

    // 글 전체 조회
    public List<Article> findAll() {
        return blogRepository.findAll();
    }

    // 글 하나 조회, 없으면 예외 발생
    public Article findById(long id) {
        return blogRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("not found: " + id));
    }

    // 글 삭제
    public void delete(long id) {
        blogRepository.deleteById(id);
    }

    // 글 수정, 트랜잭션이 끝날 때 바뀐 값이 DB에 자동 반영됨
    @Transactional
    public Article update(long id, UpdateArticleRequest request) {
        Article article = blogRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("not found: " + id));

        article.update(request.getTitle(), request.getContent());

        return article;
    }
}
