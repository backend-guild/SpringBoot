package me.songeunyeol.week05.exception;

import java.time.LocalDateTime;
import java.util.stream.Collectors;

import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@Slf4j
@RestControllerAdvice
public class ApiExceptionHandler {

    @ExceptionHandler(ArticleNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleArticleNotFound(ArticleNotFoundException e,
                                                               HttpServletRequest request) {
        ErrorType errorType = ErrorType.ARTICLE_NOT_FOUND;
        log.warn("글 조회 실패: {}", e.getMessage());

        return ResponseEntity.status(errorType.getStatus())
                .body(new ErrorResponse(
                        errorType.getStatus().value(),
                        errorType.name(),
                        errorType.getMessage(),
                        request.getRequestURI(),
                        LocalDateTime.now()));
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponse> handleValidation(MethodArgumentNotValidException e,
                                                          HttpServletRequest request) {
        ErrorType errorType = ErrorType.INVALID_REQUEST;
        String message = e.getBindingResult().getFieldErrors().stream()
                .map(error -> error.getField() + ": " + error.getDefaultMessage())
                .collect(Collectors.joining(", "));
        log.warn("요청 값 검증 실패: {}", message);

        return ResponseEntity.status(errorType.getStatus())
                .body(new ErrorResponse(
                        errorType.getStatus().value(),
                        errorType.name(),
                        message,
                        request.getRequestURI(),
                        LocalDateTime.now()));
    }
}
