package com.fb_page_hub.fb_page_hub.facebook_page_users.repository.provider;
import org.apache.ibatis.jdbc.SQL;
public class FacebookPageUsersProvider {
    // ===============================================================
    // ============== Start FacebookPageUsersProvider ================
    // ===============================================================
    
    // ============== Index FacebookPageUsersProvider ================
    public String BuildIndexFacebookPageUsersProvider(){
        return new SQL(){{
            SELECT("*");
            FROM("facebook_page_users");
        }}.toString();
    }

    // ============ Create FacebookPageUsersProvider =================
    public String BuildInsertFacebookPageUsersProvider (){
        return new SQL(){{
            INSERT_INTO("facebook_page_users");
            VALUES("page_id", "#{CFBPU.pageId}");
            VALUES("user_id", "#{CFBPU.userId}");
            VALUES("permission", "#{CFBPU.permission}");
        }}.toString();
    }

    // ============ Edit FacebookPageUsersProvider ====================
    public String BuildEditFacebookPageUsersProvider (){
        return new SQL(){{
            SELECT("*");
            FROM("facebook_page_users");
            WHERE("id = #{id}");
        }}.toString();
    }
    
    // ======== Update FacebookPageUsersProvider ======================
    public String BuildUpdateFacebookPageUserProvider(){
        return new SQL(){{
            UPDATE("facebook_page_users");
            SET("page_id = #{UFBPU.pageId}");
            SET("user_id = #{UFBPU.userId}");
            SET("permission = #{UFBPU.permission}");
            WHERE("id = #{UFBPU.id}");
        }}.toString();
    }

    // ============ Deleted FacebookPageUsersProvider =================
    public String BuildDeletedFacebookPageUserProvider(){
        return new SQL(){{
            DELETE_FROM("facebook_page_users");
            WHERE("id = #{id}");
        }}.toString();
    }
    // ===============================================================
    // ============== End FacebookPageUsersProvider ==================
    // ===============================================================

}
