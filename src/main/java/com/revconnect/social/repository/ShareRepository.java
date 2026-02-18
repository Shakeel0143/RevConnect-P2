package com.revconnect.social.repository;

import com.revconnect.social.entity.Share;
import com.revconnect.post.entity.Post;
import com.revconnect.user.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ShareRepository extends JpaRepository<Share, Long> {

    List<Share> findByUser(User user);

    long countByPost(Post post);
}
