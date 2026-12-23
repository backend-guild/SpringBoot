package me.kimnayun.springboot.repository;

import me.kimnayun.springboot.domain.Article;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BlogRepository extends JpaRepository<Article, Long> {

}