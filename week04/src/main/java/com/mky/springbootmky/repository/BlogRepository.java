package com.mky.springbootmky.repository;

import com.mky.springbootmky.domain.Article;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BlogRepository extends JpaRepository<Article, Long> {

}
