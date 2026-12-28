package me.songeunyeol.week05.repository;

import me.songeunyeol.week05.domain.Article;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BlogRepository extends JpaRepository<Article, Long> {
}
