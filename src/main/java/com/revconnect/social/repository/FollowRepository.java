package com.revconnect.social.repository;

import com.revconnect.social.entity.Follow;
import com.revconnect.user.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FollowRepository extends JpaRepository<Follow, Long> {
    boolean existsByFollowerAndFollowing(User follower, User following);
}

