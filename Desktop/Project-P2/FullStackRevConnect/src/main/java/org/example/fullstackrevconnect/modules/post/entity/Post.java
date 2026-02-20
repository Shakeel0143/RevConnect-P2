package org.example.fullstackrevconnect.modules.post.entity;

import jakarta.persistence.*;
import lombok.*;
import org.example.fullstackrevconnect.modules.auth.entity.User;

import java.time.LocalDateTime;

@Entity
@Table(name = "posts")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Post {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "post_id")
    private Long postId;

    @Column(name = "post_content", nullable = false)
    private String postContent;

    private String hashtags;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @Column(name = "is_pinned")
    private boolean pinned;

    // Foreign Key mapping instead of userId int
    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    @Column(name = "post_type")
    private String postType;
}