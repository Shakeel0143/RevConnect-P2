package org.example.fullstackrevconnect.modules.post.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "follows")
@Getter
@Setter
public class Follow {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;   // ✅ REQUIRED

    @ManyToOne
    @JoinColumn(name = "follower_id")
    private org.example.fullstackrevconnect.modules.auth.entity.User follower;

    @ManyToOne
    @JoinColumn(name = "following_id")
    private org.example.fullstackrevconnect.modules.auth.entity.User following;
}