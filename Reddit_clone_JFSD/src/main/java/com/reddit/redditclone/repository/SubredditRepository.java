package com.reddit.redditclone.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import com.reddit.redditclone.entity.Subreddit;

public interface SubredditRepository extends JpaRepository<Subreddit, Long>, JpaSpecificationExecutor<Subreddit> {

}
