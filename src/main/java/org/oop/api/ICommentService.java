package org.oop.api;

import org.oop.model.Comment;

import java.util.List;

public interface ICommentService {
    Comment createComment(long id, String comment);
    List<Comment> getAllComments(long articleId);
}

