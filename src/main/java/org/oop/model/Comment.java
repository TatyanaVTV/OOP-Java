package org.oop.model;

public class Comment {
    private Long id;
    private Long articleId;
    private String commentText;
    private Long userId;

    // Конструктор по умолчанию
    public Comment() {
    }

    // Конструктор с параметрами
    public Comment(Long id, Long articleId, String commentText, Long userId) {
        this.id = id;
        this.articleId = articleId;
        this.commentText = commentText;
        this.userId = userId;
    }

    // Геттеры
    public Long getId() {
        return this.id;
    }

    public Long getArticleId() {
        return this.articleId;
    }

    public String getCommentText() {
        return this.commentText;
    }

    public Long getUserId() {
        return this.userId;
    }

    // Сеттеры
    public void setId(Long id) {
        this.id = id;
    }

    public void setArticleId(Long articleId) {
        this.articleId = articleId;
    }

    public void setCommentText(String commentText) {
        this.commentText = commentText;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    @Override
    public String toString() {
        return "ID: " + id + " | ID автора: " + userId + "\nТекст: " + commentText;
    }
}
