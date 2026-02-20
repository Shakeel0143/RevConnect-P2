package org.example.fullstackrevconnect.modules.post.controller;



import lombok.RequiredArgsConstructor;
import org.example.fullstackrevconnect.modules.post.entity.Post;
import org.example.fullstackrevconnect.modules.post.service.PostService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/posts")
@RequiredArgsConstructor
@CrossOrigin("*")
public class PostController {

    private final PostService postService;

    // ✅ Create Post (Authenticated user only)
    @PostMapping
    public ResponseEntity<Post> createPost(@RequestBody Map<String, String> request) {

        String username =
                SecurityContextHolder.getContext().getAuthentication().getName();

        Post post = postService.createPost(
                username,
                request.get("content"),
                request.get("hashtags"),
                request.get("postType")
        );

        return ResponseEntity.ok(post);
    }

    // ✅ View Feed
    @GetMapping("/feed")
    public ResponseEntity<List<Post>> viewFeed() {
        return ResponseEntity.ok(postService.viewFeed());
    }

    // ✅ View My Posts
    @GetMapping("/my")
    public ResponseEntity<List<Post>> viewMyPosts() {

        String username =
                SecurityContextHolder.getContext().getAuthentication().getName();

        return ResponseEntity.ok(postService.viewMyPosts(username));
    }

    // ✅ Update Post
    @PutMapping("/{postId}")
    public ResponseEntity<Post> updatePost(
            @PathVariable Long postId,
            @RequestBody Map<String, String> request ) {

        String username =
                SecurityContextHolder.getContext().getAuthentication().getName();

        return ResponseEntity.ok(
                postService.updatePost(
                        postId,
                        username,
                        request.get("content"),
                        request.get("hashtags"),
                        request.get("postType")
                )
        );
    }

    // ✅ Delete Post
    @DeleteMapping("/{postId}")
    public ResponseEntity<String> deletePost(@PathVariable Long postId) {

        String username =
                SecurityContextHolder.getContext().getAuthentication().getName();

        postService.deletePost(postId, username);

        return ResponseEntity.ok("Post deleted successfully");
    }

    // ✅ Pin Post
    @PutMapping("/{postId}/pin")
    public ResponseEntity<Post> pinPost(@PathVariable Long postId) {

        String username =
                SecurityContextHolder.getContext().getAuthentication().getName();

        return ResponseEntity.ok(postService.pinPost(postId, username));
    }
    @GetMapping("/user/{username}")
    public ResponseEntity<List<Post>> getPostsByUsername(
            @PathVariable String username) {

        return ResponseEntity.ok(postService.getPostsByUsername(username));
    }

    @GetMapping("/feed/personalized")
    public ResponseEntity<List<Post>> personalizedFeed() {

        String username =
                SecurityContextHolder.getContext()
                        .getAuthentication()
                        .getName();

        return ResponseEntity.ok(
                postService.getPersonalizedFeed(username)
        );
    }


    @GetMapping("/feed/search")
    public ResponseEntity<List<Post>> search(
            @RequestParam String hashtag) {

        return ResponseEntity.ok(
                postService.searchByHashtag(hashtag)
        );
    }

    @GetMapping("/feed/filter/post-type")
    public ResponseEntity<List<Post>> filterByPostType(
            @RequestParam String type) {

        return ResponseEntity.ok(
                postService.filterByPostType(type)
        );
    }

    @GetMapping("/feed/filter/user-type")
    public ResponseEntity<List<Post>> filterByUserType(
            @RequestParam String role) {

        return ResponseEntity.ok(
                postService.filterByUserType(role)
        );
    }

    @GetMapping("/feed/trending")
    public ResponseEntity<List<Post>> trending() {
        return ResponseEntity.ok(postService.getTrendingPosts());
    }

    @GetMapping("/feed/pinned")
    public ResponseEntity<List<Post>> getPinnedPosts() {
        return ResponseEntity.ok(postService.getPinnedPosts());
    }
}

