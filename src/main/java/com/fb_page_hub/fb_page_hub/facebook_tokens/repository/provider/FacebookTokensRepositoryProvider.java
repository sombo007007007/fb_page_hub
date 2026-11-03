package com.fb_page_hub.fb_page_hub.facebook_tokens.repository.provider;

import org.apache.ibatis.jdbc.SQL;

public class FacebookTokensRepositoryProvider {

    // ================================
    // Logic repositoryProvider start
    // ==================================

    // Index list Token repositoryProvider
    public String getAllFacebookTokens() {
        return new SQL(){{
            SELECT("*");
            FROM("facebook_tokens");
        }}.toString();
    }

    // Create Facebook Token repositoryProvider
    public String CreateFacebook() {
        return new SQL(){{
            INSERT_INTO("facebook_tokens");
            VALUES("facebook_account_id", "#{token.facebookAccountId}");
            VALUES("token_type", "#{token.tokenType}");
            VALUES("access_token", "#{token.accessToken}");
            VALUES("expires_at", "#{token.expiresAt}");
        }}.toString();
    }

    // Get Facebook Token by ID repositoryProvider
    public String getFacebookTokenById() {
        return new SQL(){{
            SELECT("*");
            FROM("facebook_tokens");
            WHERE("id = #{id}");
        }}.toString();
    }

    // Update Facebook Token by ID repositoryProvider
    public String updateFacebookToken() {
        return new SQL(){{
            UPDATE("facebook_tokens");
            SET("facebook_account_id = #{token.facebookAccountId}");
            SET("token_type = #{token.tokenType}");
            SET("access_token = #{token.accessToken}");
            SET("expires_at = #{token.expiresAt}");
            WHERE("id = #{token.id}");
        }}.toString();
    }   

    // Delete Facebook Token by ID repositoryProvider
    public String deleteFacebookToken() {
        return new SQL(){{
            DELETE_FROM("facebook_tokens");
            WHERE("id = #{id}");
        }}.toString();
    }

    // =================================
    // Logic repositoryProvider end
    // =================================

}
