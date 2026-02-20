package org.example.fullstackrevconnect.modules.post.service;

import org.example.fullstackrevconnect.modules.post.entity.Post;
import java.util.List;

public interface PostService {

    Post createPost(String username, String content, String hashtags,String postType);

    List<Post> viewFeed();

    List<Post> viewMyPosts(String username);

    Post updatePost(Long postId, String username, String content, String hashtags , String postType);

    void deletePost(Long postId, String username);

    Post pinPost(Long postId, String username);

    List<Post> getPostsByUsername(String username);

    // 🔥 ADD THESE
    List<Post> getPersonalizedFeed(String username);

    List<Post> searchByHashtag(String hashtag);

    List<Post> filterByPostType(String type);

    List<Post> filterByUserType(String role);

    List<Post> getTrendingPosts();

    List<Post> getPinnedPosts();
}