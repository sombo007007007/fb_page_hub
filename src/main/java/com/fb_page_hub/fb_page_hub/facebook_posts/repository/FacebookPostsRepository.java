package com.fb_page_hub.fb_page_hub.facebook_posts.repository;

import java.util.List;

import org.apache.ibatis.annotations.DeleteProvider;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.SelectProvider;
import org.apache.ibatis.annotations.UpdateProvider;
import org.springframework.stereotype.Repository;

import com.fb_page_hub.fb_page_hub.facebook_posts.models.FacebookPostModels;
import com.fb_page_hub.fb_page_hub.facebook_posts.repository.provider.FacebookPostsProvider;

@Repository 
@Mapper
public interface FacebookPostsRepository {
    // ===============================
    // Facebook Posts Repository starts here
    // ===============================
    
    // ==============Index Facebook Posts====================
    @SelectProvider (type = FacebookPostsProvider.class, method = "indexFacebookPosts")
    List<FacebookPostModels> indexFacebookPosts();

    // ==============Create Facebook Posts====================
    @SelectProvider (type = FacebookPostsProvider.class, method = "createFacebookPosts")
    void createFacebookPosts(@Param ("CFP") FacebookPostModels facebookPostModels);

    // ==============Edit Facebook Posts====================
    @SelectProvider (type = FacebookPostsProvider.class, method = "editFacebookPosts")
    FacebookPostModels editFacebookPosts(@Param ("id") Long id);

    // ==============Update Facebook Posts====================
    @UpdateProvider  (type = FacebookPostsProvider.class, method = "updateFacebookPosts")
    void updateFacebookPosts(@Param ("UFP") FacebookPostModels facebookPostModels);

    // ==============Delete Facebook Posts====================
    @DeleteProvider  (type = FacebookPostsProvider.class, method = "deleteFacebookPosts")
    void deleteFacebookPosts(@Param ("id") Long id);

    // ===============================
    // Facebook Posts Repository ends here
    // ===============================

}
