package org.oop.service;

import org.oop.api.IAuthService;
import org.oop.api.ICommentService;
import org.oop.api.dao.ICommentDao;
import org.oop.di.Injector;
import org.oop.model.Comment;

import java.util.List;

public class CommentService implements ICommentService {
    private final ICommentDao commentDao;
    private final IAuthService authService;

    public CommentService() {
        this.commentDao = Injector.getInstance().getService(ICommentDao.class);
        this.authService = Injector.getInstance().getService(IAuthService.class);
    }

    @Override
    public Comment createComment(long articleId, String text) {
        long authorId = authService.getCurrentUserId();
        Comment newComment = new Comment(0L, articleId, text, authorId == -1 ? 0L : authorId);
        return commentDao.createComment(newComment);
    }

    @Override
    public List<Comment> getAllComments(long articleId) {
        return commentDao.getAllComments(articleId);
    }
}
