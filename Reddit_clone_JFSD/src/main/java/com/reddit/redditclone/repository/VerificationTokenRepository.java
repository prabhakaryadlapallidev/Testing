package com.reddit.redditclone.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import com.reddit.redditclone.entity.User;
import com.reddit.redditclone.entity.VerificationToken;

public interface VerificationTokenRepository extends JpaRepository<VerificationToken, Long>, JpaSpecificationExecutor<VerificationToken> {
	
	Optional<VerificationToken> findByToken(String token);

    void deleteByUser(User user);
}
