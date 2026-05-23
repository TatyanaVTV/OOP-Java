package org.oop.dao;

import org.oop.api.dao.ICommentDao;
import org.oop.model.Comment;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CommentDao extends Dao implements ICommentDao {

    @Override
    public Comment createComment(Comment comment) {
        String query = "INSERT INTO comments (article_id, comment_text, user_id) VALUES (?, ?, ?)";
        try (Connection connection = getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(query, Statement.RETURN_GENERATED_KEYS)) {

            preparedStatement.setLong(1, comment.getArticleId());
            preparedStatement.setString(2, comment.getCommentText());
            preparedStatement.setLong(3, comment.getUserId());

            int affectedRows = preparedStatement.executeUpdate();
            if (affectedRows == 0) {
                throw new SQLException("Creating comment failed, no rows affected.");
            }

            try (ResultSet generatedKeys = preparedStatement.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    comment.setId(generatedKeys.getLong(1));
                } else {
                    throw new SQLException("Creating comment failed, no ID obtained.");
                }
            }

            return comment;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public List<Comment> getAllComments(Long articleId) {
        var foundComments = new ArrayList<Comment>();

        String query = "SELECT * FROM comments WHERE article_id = ?";
        try (Connection connection = getConnection();
             var preparedStatement = connection.prepareStatement(query)
        ) {
            preparedStatement.setLong(1, articleId);

            try (ResultSet foundRows = preparedStatement.executeQuery()) {
                while (foundRows.next()) {
                    var comment = new Comment();
                    comment.setId(foundRows.getLong("id"));
                    comment.setArticleId(foundRows.getLong("article_id"));
                    comment.setCommentText(foundRows.getString("comment_text"));
                    comment.setUserId(foundRows.getLong("user_id"));

                    foundComments.add(comment);
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return foundComments;
    }
}