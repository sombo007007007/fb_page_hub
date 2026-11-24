package com.fb_page_hub.fb_page_hub.facebook_comments.repository.provider;
import org.apache.ibatis.jdbc.SQL;

public class FacebookCommentsProvider {

    // ==========================================================
    // ============= FacebookCommentsProvider Start =============
    // ==========================================================

    // ============= List FacebookComment =======================
    public String BuildIndexFacebookComment(){
        return new SQL(){{
            SELECT("*");
            FROM("facebook_comments");
        }}.toString();
    }

    // ============== Create FacebookComment ====================
    public String BuildCreateFacebookComment(){
        return new SQL(){{
            INSERT_INTO("facebook_comments");
            VALUES("post_id", "#{FC.postId}");
            VALUES("facebook_comment_id", "#{FC.facebookCommentId}");
            VALUES("facebook_user_id", "#{FC.facebookUserId}");
            VALUES("parent_comment_id", "#{FC.parentCommentId, jdbcType=BIGINT }");
            VALUES("author_name", "#{FC.authorName}");
            VALUES("message", "#{FC.message}");
            VALUES("status", "#{FC.status}");
        }}.toString();
    }
    
    // ============Edit FacebookComment ============================
    public String BuildEditFacebookComment(){
        return new SQL(){{
            SELECT("*");
            FROM("facebook_comments");
            WHERE("id = #{id}");
        }}.toString();
    }

    // =========== Update FacebookComment ===========================
    public String BuildUFBC(){
        return new SQL(){{
            UPDATE("facebook_comments");
            SET("post_id = #{UFC.postId}");
            SET("facebook_comment_id = #{UFC.facebookCommentId }");
            SET("facebook_user_id = #{UFC.facebookUserId}");
            SET("parent_comment_id = #{UFC.parentCommentId, jdbcType=BIGINT}");
            SET("author_name = #{UFC.authorName}");
            SET("message = #{UFC.message}");
            SET("status = #{UFC.status}");
            WHERE("id = #{UFC.id}");
        }}.toString();
    }

    // ================ DELEte FacebookComment =====================
    public String BuildDFBC(){
        return new SQL(){{
            DELETE_FROM("facebook_comments");
            WHERE("id = #{id}");
        }}.toString();
    }

    // ==========================================================
    // ============ FacebookCommentsProvider end ================
    // ==========================================================
}
