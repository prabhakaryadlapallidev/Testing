package com.reddit.redditclone.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import com.reddit.redditclone.entity.User;

public interface UserRepository extends JpaRepository<User, Long>,JpaSpecificationExecutor<User>  {

}
