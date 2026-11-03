package com.fb_page_hub.fb_page_hub.facebook_pages.repository.provider;

import org.apache.ibatis.jdbc.SQL;

public class FacebookPageRepositoryProvider {
    // ====================================
    // Logic FacebookPage Repository Provider Start
    // ====================================

    // Build Index Facebook Page
    public String BuildIndexFacebookPage() {
        StringBuilder sql = new StringBuilder();
        sql.append("SELECT * FROM facebook_pages");
        return sql.toString();
    }

    // Build Create Facebook Page
    public String BuildCreateFacebookPage() {
        return new SQL() {
            {

                INSERT_INTO("facebook_pages");
                VALUES("facebook_account_id ", "#{CFP.facebookAccountId}");
                VALUES("page_access_token_id", "#{CFP.pageAccessTokenId}");
                VALUES("facebook_page_id", "#{CFP.facebookPageId}");
                VALUES("page_name ", "#{CFP.pageName}");
                VALUES("username", "#{CFP.username}");
                VALUES("category", "#{CFP.category}");
                VALUES("profile_picture_url", "#{CFP.profilePictureUrl}");
                VALUES("status", "#{CFP.status}");
            }
        }.toString();
    }

    // Build Edit Facebook Page
    public String BuildEditsFacebookPage() {
        return new SQL() {
            {
                SELECT("*");
                FROM("facebook_pages");
                WHERE("id = #{id}");
            }
        }.toString();
    }

    // Build Update Facebook Page
    public String BuildUpdateFacebookPage() {
        return new SQL() {
            {
                UPDATE("facebook_pages");
                SET("facebook_account_id = #{UFP.facebookAccountId}");
                SET("page_access_token_id = #{UFP.pageAccessTokenId}");
                SET("facebook_page_id = #{UFP.facebookPageId}");
                SET("page_name = #{UFP.pageName}");
                SET("username = #{UFP.username}");
                SET("category = #{UFP.category}");
                SET("profile_picture_url = #{UFP.profilePictureUrl}");
                SET("status = #{UFP.status}");
                WHERE("id = #{UFP.id}");
            }
        }.toString();
    }

    // Build Delete Facebook Page
    public String BuildDeleteFacebookPage() {
        return new SQL() {
            {
                DELETE_FROM("facebook_pages");
                WHERE("id = #{id}");
            }
        }.toString();
    }

    // ====================================
    // Logic FacebookPage Repository Provider End
    // ====================================
}
