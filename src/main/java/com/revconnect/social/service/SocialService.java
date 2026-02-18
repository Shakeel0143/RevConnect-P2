package com.revconnect.social.service;

import com.revconnect.social.dto.CommentRequest;

public interface SocialService {

    void likePost(Long postId);

    void unlikePost(Long postId);

    void commentPost(Long postId, CommentRequest request);

    void deleteComment(Long commentId);

    void sendConnectionRequest(Long userId);

    void acceptRequest(Long requestId);

    void rejectRequest(Long requestId);

    void followUser(Long userId);

    void unfollowUser(Long userId);
}
