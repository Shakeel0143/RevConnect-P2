//package com.revconnect.social.service.impl;
//
//import com.revconnect.common.aop.Audit;
//import com.revconnect.common.exception.CustomException;
//import com.revconnect.common.exception.ResourceNotFoundException;
//import com.revconnect.common.security.SecurityUtils;
//import com.revconnect.notification.service.NotificationService;
//import com.revconnect.post.entity.Post;
//import com.revconnect.post.repository.PostRepository;
//import com.revconnect.social.dto.CommentRequest;
//import com.revconnect.social.entity.*;
//import com.revconnect.social.repository.*;
//import com.revconnect.social.service.SocialService;
//import com.revconnect.user.entity.User;
//import com.revconnect.user.repository.UserRepository;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.security.access.prepost.PreAuthorize;
//import org.springframework.stereotype.Service;
//import org.springframework.transaction.annotation.Transactional;
//
//@Service
//@Transactional
//public class SocialServiceImpl implements SocialService {
//
//    @Autowired
//    private UserRepository userRepository;
//
//    @Autowired
//    private PostRepository postRepository;
//
//    @Autowired
//    private LikeRepository likeRepository;
//
//    @Autowired
//    private CommentRepository commentRepository;
//
//    @Autowired
//    private FollowRepository followRepository;
//
//    @Autowired
//    private ConnectionRequestRepository connectionRequestRepository;
//
//    @Autowired
//    private ConnectionRepository connectionRepository;
//
//    @Autowired
//    private NotificationService notificationService;
//
//    // ================= LIKE =================
//
//    @Override
//    @Audit(action = "LIKE_POST")
//    public void likePost(Long postId) {
//
//        String username = SecurityUtils.getCurrentUsername();
//
//        User user = userRepository.findByUsername(username)
//                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
//
//        Post post = postRepository.findById(postId)
//                .orElseThrow(() -> new ResourceNotFoundException("Post not found"));
//
//        if (likeRepository.existsByUserAndPost(user, post)) {
//            throw new CustomException("Post already liked");
//        }
//
//        Like like = new Like();
//        like.setUser(user);
//        like.setPost(post);
//
//        likeRepository.save(like);
//
//        if (!post.getAuthor().getId().equals(user.getId())) {
//            notificationService.createNotification(
//                    post.getAuthor(),
//                    "Your post was liked",
//                    post.getId()
//            );
//        }
//    }
//
//    @Override
//    @Audit(action = "UNLIKE_POST")
//    public void unlikePost(Long postId) {
//
//        String username = SecurityUtils.getCurrentUsername();
//
//        User user = userRepository.findByUsername(username)
//                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
//
//        Post post = postRepository.findById(postId)
//                .orElseThrow(() -> new ResourceNotFoundException("Post not found"));
//
//        if (!likeRepository.existsByUserAndPost(user, post)) {
//            throw new CustomException("Post not liked yet");
//        }
//
//        likeRepository.deleteByUserAndPost(user, post);
//    }
//
//    // ================= COMMENT =================
//
//    @Override
//    @Audit(action = "COMMENT_POST")
//    public void commentPost(Long postId, CommentRequest request) {
//
//        if (request.getContent() == null || request.getContent().trim().isEmpty()) {
//            throw new CustomException("Comment cannot be empty");
//        }
//
//        String username = SecurityUtils.getCurrentUsername();
//
//        User user = userRepository.findByUsername(username)
//                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
//
//        Post post = postRepository.findById(postId)
//                .orElseThrow(() -> new ResourceNotFoundException("Post not found"));
//
//        Comment comment = new Comment();
//        comment.setContent(request.getContent());
//        comment.setUser(user);
//        comment.setPost(post);
//
//        commentRepository.save(comment);
//
//        if (!post.getAuthor().getId().equals(user.getId())) {
//            notificationService.createNotification(
//                    post.getAuthor(),
//                    "New comment on your post",
//                    post.getId()
//            );
//        }
//    }
//
//    @Override
//    @Audit(action = "DELETE_COMMENT")
//    public void deleteComment(Long commentId) {
//
//        Comment comment = commentRepository.findById(commentId)
//                .orElseThrow(() -> new ResourceNotFoundException("Comment not found"));
//
//        String username = SecurityUtils.getCurrentUsername();
//
//        if (!comment.getUser().getUsername().equals(username)) {
//            throw new CustomException("You can only delete your own comment");
//        }
//
//        commentRepository.delete(comment);
//    }
//
//    // ================= FOLLOW =================
//
//    @Override
//    @Audit(action = "FOLLOW_USER")
//    @PreAuthorize("hasAnyRole('USER','CREATOR','BUSINESS')")
//    public void followUser(Long userId) {
//
//        String username = SecurityUtils.getCurrentUsername();
//
//        User follower = userRepository.findByUsername(username)
//                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
//
//        User following = userRepository.findById(userId)
//                .orElseThrow(() -> new ResourceNotFoundException("Target user not found"));
//
//        if (follower.getId().equals(following.getId())) {
//            throw new CustomException("You cannot follow yourself");
//        }
//
//        if (followRepository.existsByFollowerAndFollowing(follower, following)) {
//            throw new CustomException("Already following this user");
//        }
//
//        Follow follow = new Follow();
//        follow.setFollower(follower);
//        follow.setFollowing(following);
//
//        followRepository.save(follow);
//
//        notificationService.createNotification(
//                following,
//                "You have a new follower",
//                follower.getId()
//        );
//    }
//
//    @Override
//    @Audit(action = "UNFOLLOW_USER")
//    public void unfollowUser(Long userId) {
//
//        String username = SecurityUtils.getCurrentUsername();
//
//        User follower = userRepository.findByUsername(username)
//                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
//
//        User following = userRepository.findById(userId)
//                .orElseThrow(() -> new ResourceNotFoundException("Target user not found"));
//
//        followRepository.deleteByFollowerAndFollowing(follower, following);
//    }
//
//    // ================= CONNECTION =================
//
//    @Override
//    @Audit(action = "SEND_CONNECTION_REQUEST")
//    public void sendConnectionRequest(Long userId) {
//
//        String username = SecurityUtils.getCurrentUsername();
//
//        User sender = userRepository.findByUsername(username)
//                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
//
//        User receiver = userRepository.findById(userId)
//                .orElseThrow(() -> new ResourceNotFoundException("Target user not found"));
//
//        if (sender.getId().equals(receiver.getId())) {
//            throw new CustomException("Cannot send connection request to yourself");
//        }
//
//        if (connectionRequestRepository.findBySenderAndReceiver(sender, receiver).isPresent()) {
//            throw new CustomException("Connection request already sent");
//        }
//
//        ConnectionRequest request = new ConnectionRequest();
//        request.setSender(sender);
//        request.setReceiver(receiver);
//
//        connectionRequestRepository.save(request);
//
//        notificationService.createNotification(
//                receiver,
//                "New connection request",
//                sender.getId()
//        );
//    }
//
//    @Override
//    @Audit(action = "ACCEPT_CONNECTION_REQUEST")
//    public void acceptRequest(Long requestId) {
//
//        ConnectionRequest request = connectionRequestRepository.findById(requestId)
//                .orElseThrow(() -> new ResourceNotFoundException("Request not found"));
//
//        String username = SecurityUtils.getCurrentUsername();
//
//        if (!request.getReceiver().getUsername().equals(username)) {
//            throw new CustomException("Only receiver can accept request");
//        }
//
//        request.setStatus(ConnectionRequestStatus.ACCEPTED);
//
//        Connection connection = new Connection();
//        connection.setUser1(request.getSender());
//        connection.setUser2(request.getReceiver());
//
//        connectionRepository.save(connection);
//    }
//
//    @Override
//    @Audit(action = "REJECT_CONNECTION_REQUEST")
//    public void rejectRequest(Long requestId) {
//
//        ConnectionRequest request = connectionRequestRepository.findById(requestId)
//                .orElseThrow(() -> new ResourceNotFoundException("Request not found"));
//
//        String username = SecurityUtils.getCurrentUsername();
//
//        if (!request.getReceiver().getUsername().equals(username)) {
//            throw new CustomException("Only receiver can reject request");
//        }
//
//        request.setStatus(ConnectionRequestStatus.REJECTED);
//    }
//}

