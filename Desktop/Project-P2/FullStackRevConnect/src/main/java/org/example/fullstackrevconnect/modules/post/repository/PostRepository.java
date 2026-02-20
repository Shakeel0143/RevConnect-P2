package org.example.fullstackrevconnect.modules.post.repository;

import org.example.fullstackrevconnect.modules.post.entity.Post;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface PostRepository extends JpaRepository<Post, Long> {

    List<Post> findAllByOrderByCreatedAtDesc();

    List<Post> findByUserIdOrderByCreatedAtDesc(Long userId);

    Optional<Post> findByPostIdAndUserId(Long postId, Long userId);

    List<Post> findByUserIdInOrderByCreatedAtDesc(List<Long> userIds);

    List<Post> findTop10ByOrderByCreatedAtDesc();

    // 🔥 ADD THIS
    List<Post> findByHashtagsContainingIgnoreCase(String hashtag);

    List<Post> findByPostTypeIgnoreCase(String postType);

    // 🔥 FIX THIS (important underscore)
    List<Post> findByUser_RoleIgnoreCase(String role);

    List<Post> findByPinnedTrueOrderByCreatedAtDesc();

}