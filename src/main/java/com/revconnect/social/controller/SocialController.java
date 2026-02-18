package com.revconnect.social.controller;

import com.revconnect.common.response.ApiResponse;
import com.revconnect.social.dto.CommentRequest;
import com.revconnect.social.service.SocialService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/social")
public class SocialController {

    @Autowired
    private SocialService socialService;

    @PostMapping("/like/{postId}")
    public ResponseEntity<ApiResponse<String>> likePost(@PathVariable Long postId) {

        socialService.likePost(postId);

        return ResponseEntity.ok(
                new ApiResponse<>(200, "Post liked successfully", null));
    }

    @DeleteMapping("/unlike/{postId}")
    public ResponseEntity<ApiResponse<String>> unlikePost(@PathVariable Long postId) {

        socialService.unlikePost(postId);

        return ResponseEntity.ok(
                new ApiResponse<>(200, "Post unliked successfully", null));
    }

    @PostMapping("/comment/{postId}")
    public ResponseEntity<ApiResponse<String>> commentPost(
            @PathVariable Long postId,
            @RequestBody CommentRequest request) {

        socialService.commentPost(postId, request);

        return ResponseEntity.ok(
                new ApiResponse<>(200, "Comment added successfully", null));
    }

    @DeleteMapping("/comment/{commentId}")
    public ResponseEntity<ApiResponse<String>> deleteComment(
            @PathVariable Long commentId) {

        socialService.deleteComment(commentId);

        return ResponseEntity.ok(
                new ApiResponse<>(200, "Comment deleted successfully", null));
    }

    @PostMapping("/follow/{userId}")
    public ResponseEntity<ApiResponse<String>> followUser(@PathVariable Long userId) {

        socialService.followUser(userId);

        return ResponseEntity.ok(
                new ApiResponse<>(200, "Followed successfully", null));
    }

    @DeleteMapping("/unfollow/{userId}")
    public ResponseEntity<ApiResponse<String>> unfollowUser(@PathVariable Long userId) {

        socialService.unfollowUser(userId);

        return ResponseEntity.ok(
                new ApiResponse<>(200, "Unfollowed successfully", null));
    }

    @PostMapping("/connect/{userId}")
    public ResponseEntity<ApiResponse<String>> sendConnectionRequest(
            @PathVariable Long userId) {

        socialService.sendConnectionRequest(userId);

        return ResponseEntity.ok(
                new ApiResponse<>(200, "Connection request sent", null));
    }

    @PutMapping("/connect/accept/{requestId}")
    public ResponseEntity<ApiResponse<String>> acceptRequest(
            @PathVariable Long requestId) {

        socialService.acceptRequest(requestId);

        return ResponseEntity.ok(
                new ApiResponse<>(200, "Connection request accepted", null));
    }

    @PutMapping("/connect/reject/{requestId}")
    public ResponseEntity<ApiResponse<String>> rejectRequest(
            @PathVariable Long requestId) {

        socialService.rejectRequest(requestId);

        return ResponseEntity.ok(
                new ApiResponse<>(200, "Connection request rejected", null));
    }
}
