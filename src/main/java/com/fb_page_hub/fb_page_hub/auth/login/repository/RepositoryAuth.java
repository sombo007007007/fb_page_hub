package com.fb_page_hub.fb_page_hub.auth.login.repository;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.SelectProvider;
import org.springframework.stereotype.Repository;

import com.fb_page_hub.fb_page_hub.auth.login.repository.repositoryprovider.RepositoryAuthProvider;
import com.fb_page_hub.fb_page_hub.auth.register.model.RegisterModels;

@Repository 
@Mapper 
public interface RepositoryAuth {
    
    // Login method to find a user by username
    @SelectProvider (type = RepositoryAuthProvider.class, method = "BuildSelectByUsername")
    RegisterModels findByUsername(@Param("username") String username);
}
