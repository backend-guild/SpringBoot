package me.leejaein.week05.repository;

import me.leejaein.week05.domain.Article;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BlogRepository extends JpaRepository<Article, Long> {

}
