package com.revconnect.social.repository;

import com.revconnect.social.entity.ConnectionRequest;
import com.revconnect.user.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ConnectionRequestRepository extends JpaRepository<ConnectionRequest, Long> {
    Optional<ConnectionRequest> findBySenderAndReceiver(User sender, User receiver);
}

