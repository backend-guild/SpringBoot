package me.suyeon.springbootdeveloper.service;

import me.suyeon.springbootdeveloper.domain.Article;
import me.suyeon.springbootdeveloper.dto.AddArticleRequest;
import me.suyeon.springbootdeveloper.repository.BlogRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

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
}
