package com.examly.springapp.service;

import com.examly.springapp.model.Comment;
import java.util.List;

public interface CommentService {
    Comment addComment(Comment comment);
    List<Comment> getAllComments();
    Comment getCommentById(int id);
    Comment updateComment(int id, Comment comment);
}