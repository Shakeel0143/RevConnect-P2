package com.revconnect.social.repository;

import com.revconnect.social.entity.Comment;
import com.revconnect.post.entity.Post;
import com.revconnect.user.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CommentRepository extends JpaRepository<Comment, Long> {

    List<Comment> findByPost(Post post);

    List<Comment> findByUser(User user);

    long countByPost(Post post);
}
