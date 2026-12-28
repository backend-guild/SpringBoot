package me.suyeon.springbootdeveloper.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity // DB의 article 테이블과 연결되는 클래스
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED) // JPA가 사용하는 기본 생성자
public class Article {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // 기본키를 1씩 자동 증가
    @Column(name = "id", updatable = false)
    private Long id;

    @Column(name = "title", nullable = false)
    private String title;

    @Column(name = "content", nullable = false)
    private String content;

    @Builder // 어떤 필드에 어떤 값을 넣는지 이름으로 보이게 객체 생성
    public Article(String title, String content) {
        this.title = title;
        this.content = content;
    }

    // 제목과 내용 수정
    public void update(String title, String content) {
        this.title = title;
        this.content = content;
    }
}
