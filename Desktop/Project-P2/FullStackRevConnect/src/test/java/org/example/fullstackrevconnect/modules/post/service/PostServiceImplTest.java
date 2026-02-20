package org.example.fullstackrevconnect.modules.post.service;

import org.example.fullstackrevconnect.modules.auth.entity.User;
import org.example.fullstackrevconnect.modules.auth.repository.UserRepository;
import org.example.fullstackrevconnect.modules.post.entity.Follow;
import org.example.fullstackrevconnect.modules.post.entity.Post;
import org.example.fullstackrevconnect.modules.post.repository.FollowRepository;
import org.example.fullstackrevconnect.modules.post.repository.PostRepository;
import org.example.fullstackrevconnect.modules.post.service.impl.PostServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class PostServiceImplTest {

    @Mock
    private PostRepository postRepository;

    @Mock
    private UserRepository userRepository;

    @Mock
    private FollowRepository followRepository;

    @InjectMocks
    private PostServiceImpl postService;

    private User user;
    private Post post;

    @BeforeEach
    void setup() {

        user = User.builder()
                .id(1L)
                .username("vicky")
                .role("ROLE_USER")
                .build();

        post = Post.builder()
                .postId(1L)
                .postContent("Hello")
                .hashtags("#test")
                .createdAt(LocalDateTime.now())
                .pinned(false)
                .user(user)
                .postType("TEXT")
                .build();
    }

    // ✅ CREATE POST
    @Test
    void testCreatePost() {

        when(userRepository.findByUsername("vicky"))
                .thenReturn(Optional.of(user));

        when(postRepository.save(any(Post.class)))
                .thenReturn(post);

        Post result = postService.createPost(
                "vicky", "Hello", "#test" , "IAMGE"
        );

        assertNotNull(result);
        verify(postRepository, times(1)).save(any(Post.class));
    }

    // ✅ VIEW FEED
    @Test
    void testViewFeed() {

        when(postRepository.findAllByOrderByCreatedAtDesc())
                .thenReturn(List.of(post));

        List<Post> result = postService.viewFeed();

        assertEquals(1, result.size());
    }

    // ✅ PERSONALIZED FEED
    @Test
    void testPersonalizedFeed() {

        Follow follow = new Follow();
        follow.setFollowing(user);

        when(userRepository.findByUsername("vicky"))
                .thenReturn(Optional.of(user));

        when(followRepository.findByFollowerId(1L))
                .thenReturn(List.of(follow));

        when(postRepository.findByUserIdInOrderByCreatedAtDesc(anyList()))
                .thenReturn(List.of(post));

        List<Post> result = postService.getPersonalizedFeed("vicky");

        assertFalse(result.isEmpty());
    }

    // ✅ FILTER BY POST TYPE
    @Test
    void testFilterByPostType() {

        when(postRepository.findByPostTypeIgnoreCase("TEXT"))
                .thenReturn(List.of(post));

        List<Post> result = postService.filterByPostType("TEXT");

        assertEquals(1, result.size());
    }

    // ✅ FILTER BY USER ROLE
    @Test
    void testFilterByUserRole() {

        when(postRepository.findByUser_RoleIgnoreCase("ROLE_USER"))
                .thenReturn(List.of(post));

        List<Post> result = postService.filterByUserType("ROLE_USER");

        assertEquals(1, result.size());
    }

    // ✅ TRENDING POSTS
    @Test
    void testTrendingPosts() {

        when(postRepository.findTop10ByOrderByCreatedAtDesc())
                .thenReturn(List.of(post));

        List<Post> result = postService.getTrendingPosts();

        assertEquals(1, result.size());
    }

    // ✅ PIN POST
    @Test
    void testPinPost() {

        when(userRepository.findByUsername("vicky"))
                .thenReturn(Optional.of(user));

        when(postRepository.findByPostIdAndUserId(1L, 1L))
                .thenReturn(Optional.of(post));

        when(postRepository.save(post)).thenReturn(post);

        Post result = postService.pinPost(1L, "vicky");

        assertTrue(result.isPinned());
    }
}