package me.leejaein.week04.repository;

import me.leejaein.week04.domain.Article;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BlogRepository extends JpaRepository<Article, Long> {

}
