package org.oop.commands;

import org.oop.api.IArticleService;
import org.oop.api.ICommand;
import org.oop.api.ICommentService;
import org.oop.commands.menu.BaseCommand;
import org.oop.commands.menu.MainMenu;
import org.oop.di.Injector;
import org.oop.model.Article;

import java.util.List;

import static java.util.Objects.isNull;

public class CommentArticleCommand extends BaseCommand {
    private final IArticleService articleService;
    private final ICommentService commentService;

    public CommentArticleCommand() {
        this.articleService = Injector.getInstance().getService(IArticleService.class);
        this.commentService = Injector.getInstance().getService(ICommentService.class);
    }

    @Override
    public ICommand execute() {
        List<Article> articles = articleService.getAllArticles();

        long articleId = -1;
        if (articles.isEmpty()) {
            ioService.printLine("Нет доступных статей для комментирования.");
        } else {
            articleId = ioService.printArticles(articles, articleService, commentService);
        }
        if (articleId == -1) return new MainMenu();

        String choice = ioService.prompt("Хотите добавить комментарий}? (y/n):");

        try {
            if (choice.equalsIgnoreCase("y")) {
                String commentText = ioService.prompt("Введите текст комментария: ");
                var comment = commentService.createComment(articleId, commentText);
                if (!isNull(comment)) {
                    ioService.printLine("Комментарий к статье c ID '" + articleId + "' был успешно добавлен.");
                }
            }

            return new MainMenu();
        } catch (Exception e) {
            ioService.printLine("Ошибка при добавлении комментария: " + e.getMessage());
            return new MainMenu();
        }
    }

    @Override
    public String getDescription() {
        return "Прокомментировать статью";
    }
}