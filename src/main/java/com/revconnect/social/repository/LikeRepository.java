package com.revconnect.social.repository;

import com.revconnect.post.entity.Post;
import com.revconnect.social.entity.Like;
import com.revconnect.user.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LikeRepository extends JpaRepository<Like, Long> {
    boolean existsByUserAndPost(User user, Post post);
    void deleteByUserAndPost(User user, Post post);
}

