package org.example.fullstackrevconnect.modules.post.service.impl;
import org.example.fullstackrevconnect.modules.post.repository.FollowRepository;
import lombok.RequiredArgsConstructor;
import org.example.fullstackrevconnect.modules.auth.entity.User;
import org.example.fullstackrevconnect.modules.auth.repository.UserRepository;
import org.example.fullstackrevconnect.modules.post.entity.Follow;
import org.example.fullstackrevconnect.modules.post.entity.Post;
import org.example.fullstackrevconnect.modules.post.repository.PostRepository;
import org.example.fullstackrevconnect.modules.post.service.PostService;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class PostServiceImpl implements PostService {

    private final PostRepository postRepository;
    private final UserRepository userRepository;
    private final FollowRepository followRepository;
    public Post createPost(String username, String content, String hashtags , String postType) {

        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Post post = Post.builder()
                .postContent(content)
                .hashtags(hashtags)
                .postType(postType)
                .createdAt(LocalDateTime.now())
                .pinned(false)
                .user(user)
                .build();

        return postRepository.save(post);
    }

    public List<Post> viewFeed() {
        return postRepository.findAllByOrderByCreatedAtDesc();
    }

    public List<Post> viewMyPosts(String username) {

        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));

        return postRepository.findByUserIdOrderByCreatedAtDesc(user.getId());
    }

    public Post updatePost(Long postId, String username, String content, String hashtags ,  String postType) {

        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Post post = postRepository.findByPostIdAndUserId(postId, user.getId())
                .orElseThrow(() -> new RuntimeException("Not allowed"));

        post.setPostContent(content);
        post.setHashtags(hashtags);
        post.setPostType(postType);

        return postRepository.save(post);
    }

    public void deletePost(Long postId, String username) {

        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Post post = postRepository.findByPostIdAndUserId(postId, user.getId())
                .orElseThrow(() -> new RuntimeException("Not allowed"));

        postRepository.delete(post);
    }

    public Post pinPost(Long postId, String username) {

        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Post post = postRepository.findByPostIdAndUserId(postId, user.getId())
                .orElseThrow(() -> new RuntimeException("Not allowed"));

        post.setPinned(true);

        return postRepository.save(post);
    }
    public List<Post> getPostsByUsername(String username) {

        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));

        return postRepository
                .findByUserIdOrderByCreatedAtDesc(user.getId());
    }

    @Override
    public List<Post> getPersonalizedFeed(String username) {

        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));

        // Get people this user follows
        List<Follow> follows =
                followRepository.findByFollowerId(user.getId());

        List<Long> userIds = follows.stream()
                .map(f -> f.getFollowing().getId())
                .collect(Collectors.toList());

        // Add own id
        userIds.add(user.getId());

        return postRepository
                .findByUserIdInOrderByCreatedAtDesc(userIds);
    }

    @Override
    public List<Post> searchByHashtag(String hashtag) {
        return postRepository.findByHashtagsContainingIgnoreCase(hashtag);
    }


    @Override
    public List<Post> filterByPostType(String type) {
        return postRepository.findByPostTypeIgnoreCase(type);
    }

    @Override
    public List<Post> filterByUserType(String role) {
        return postRepository.findByUser_RoleIgnoreCase(role);
    }

    @Override
    public List<Post> getTrendingPosts() {
        return postRepository.findTop10ByOrderByCreatedAtDesc();
    }

    @Override
    public List<Post> getPinnedPosts() {
        return postRepository.findByPinnedTrueOrderByCreatedAtDesc();
    }

}