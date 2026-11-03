package com.fb_page_hub.fb_page_hub.facebook_posts.repository.provider;

import org.apache.ibatis.jdbc.SQL;

public class FacebookPostsProvider {

    // =============================
    // facebook Post Provider starts
    // =============================

    // ========== index Facebook Posts====================
    public String indexFacebookPosts() {
        return new SQL(){{
            SELECT("*");
            FROM("facebook_posts");
        }}.toString();
    }

    // ========== create Facebook Posts====================
    public String createFacebookPosts() {
        return new SQL(){{
            INSERT_INTO("facebook_posts");
            VALUES("page_id", "#{CFP.pageId}");
            VALUES("facebook_post_id", "#{CFP.facebookPostId}");
            VALUES("message", "#{CFP.message}");
            VALUES("media_type", "#{CFP.mediaType}");
            VALUES("media_url", "#{CFP.mediaUrl}");
            VALUES("published_at", "#{CFP.publishedAt}");
            VALUES("created_by", "#{CFP.createdBy}");
            VALUES("status", "#{CFP.status}");
        }}.toString();
    }

    // ========== edit Facebook Posts====================
    public String editFacebookPosts() {
        return new SQL(){{
            SELECT("*");
            FROM("facebook_posts");
            WHERE("id = #{id}");
        }}.toString();
    }

    // ========== update Facebook Posts====================
    public String updateFacebookPosts() {
        return new SQL(){{
            UPDATE("facebook_posts");
            SET("page_id = #{UFP.pageId}");
            SET("facebook_post_id = #{UFP.facebookPostId}");
            SET("message = #{UFP.message}");
            SET("media_type = #{UFP.mediaType}");
            SET("media_url = #{UFP.mediaUrl}");
            SET("published_at = #{UFP.publishedAt}");
            SET("created_by = #{UFP.createdBy}");
            SET("status = #{UFP.status}");
            WHERE("id = #{UFP.id}");
        }}.toString();
    }

    // ========== delete Facebook Posts====================
    public String deleteFacebookPosts() {
        return new SQL(){{
            DELETE_FROM("facebook_posts");
            WHERE("id = #{id}");
        }}.toString();
    }

    // ================================
    // Facebook Post Provider end
    // ================================

}
