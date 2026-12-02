package me.songeunyeol.week03;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class Chapter5QuizTest {

    @Test
    void question1WrongDatabaseStatement() {
        // 기본키는 NULL이 될 수 없다. 틀린 설명은 4번이다.
        int wrongStatement = 4;

        assertThat(wrongStatement).isEqualTo(4);
    }

    @Test
    void question2ObjectDatabaseTechnique() {
        String technique = "ORM";

        assertThat(technique).isEqualTo("ORM");
    }

    @Test
    void question3NotPersistenceContextFeature() {
        // 연결 풀링은 영속성 컨텍스트의 특징이 아니다.
        int notPersistenceContextFeature = 1;

        assertThat(notPersistenceContextFeature).isEqualTo(1);
    }

    @Test
    void question4AnnotationNotUsedOnEntity() {
        String annotation = "@Transactional";

        assertThat(annotation).isEqualTo("@Transactional");
    }

    @Test
    void question5CrudInterface() {
        String repository = "JpaRepository";

        assertThat(repository).isEqualTo("JpaRepository");
    }
}
