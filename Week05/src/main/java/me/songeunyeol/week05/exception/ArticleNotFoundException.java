package me.songeunyeol.week05.exception;

public class ArticleNotFoundException extends RuntimeException {

    public ArticleNotFoundException(long id) {
        super("not found article id: " + id);
    }
}
