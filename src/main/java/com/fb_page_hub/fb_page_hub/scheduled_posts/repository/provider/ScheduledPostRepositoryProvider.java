package com.fb_page_hub.fb_page_hub.scheduled_posts.repository.provider;

import org.apache.ibatis.jdbc.SQL;

public class ScheduledPostRepositoryProvider {
    // =======================================
    // Scheduled Post Repository Provider start
    // =======================================

    // =============Index Scheduled Post================
    public String getAllScheduledPosts() {
        return new SQL(){{
            SELECT("*");
            FROM("scheduled_posts");
        }}.toString();
    }
    
    // ============ Create Scheduled Post================
    public String CreateScheduledPost() {
        return new SQL(){{
            INSERT_INTO("scheduled_posts");
            VALUES("page_id", "#{CSP.pageId}");
            VALUES("facebook_post_id", "#{CSP.facebookPostId}");
            VALUES("created_by", "#{CSP.createdBy}");
            VALUES("message", "#{CSP.message}");
            VALUES("media_url", "#{CSP.mediaUrl}");
            VALUES("scheduled_at", "#{CSP.scheduledAt}");
            VALUES("published_at", "#{CSP.publishedAt}");
            VALUES("status", "#{CSP.status}");
            VALUES("error_message", "#{CSP.errorMessage}");
        }}.toString();
    }

    // ============ Edit Scheduled Post================
    public String getScheduledPostById() {
        return new SQL(){{
            SELECT("*");
            FROM("scheduled_posts");
            WHERE("id = #{id}");
        }}.toString();  
    }

    // ============ Update Scheduled Post================
    public String updateScheduledPost() {
        return new SQL(){{
            UPDATE("scheduled_posts");
            SET("page_id = #{USP.pageId}");
            SET("facebook_post_id = #{USP.facebookPostId}");
            SET("created_by = #{USP.createdBy}");
            SET("message = #{USP.message}");
            SET("media_url = #{USP.mediaUrl}");
            SET("scheduled_at = #{USP.scheduledAt}");
            SET("published_at = #{USP.publishedAt}");
            SET("status = #{USP.status}");
            SET("error_message = #{USP.errorMessage}");
            WHERE("id = #{USP.id}");
        }}.toString();  
    }

    // ============ Delete Scheduled Post================
    public String deleteScheduledPost() {
        return new SQL(){{
            DELETE_FROM("scheduled_posts");
            WHERE("id = #{id}");
        }}.toString();
    }

    // =======================================
    // Scheduled Post Repository Provider End
    // =======================================

}
