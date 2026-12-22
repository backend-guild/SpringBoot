package me.songeunyeol.week04.repository;

import me.songeunyeol.week04.domain.Article;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BlogRepository extends JpaRepository<Article, Long> {
}
