package com.BloggingApplication.BloggingApplication.repository;

import com.BloggingApplication.BloggingApplication.model.Post;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PostRepo  extends JpaRepository<Post,Integer> {

}
