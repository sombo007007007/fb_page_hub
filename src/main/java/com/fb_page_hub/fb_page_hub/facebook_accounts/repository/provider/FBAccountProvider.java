package com.fb_page_hub.fb_page_hub.facebook_accounts.repository.provider;

import org.apache.ibatis.jdbc.SQL;

public class FBAccountProvider {

    // get all accounts from the "facebook_accounts" table
 public String getAllAccounts() {
        return new SQL() {{
            SELECT("*");
            FROM("facebook_accounts");
        }}.toString();
    }

// get with models
 public String InsertAllAccounts() {
        return new SQL() {{
            INSERT_INTO("facebook_accounts");
            VALUES("user_id", "#{fbAccount.userId}");
            VALUES("facebook_user_id", "#{fbAccount.facebookUserId}");
            VALUES("facebook_name", "#{fbAccount.facebookName}");
            VALUES("email", "#{fbAccount.email}");
            VALUES("status", "#{fbAccount.status}");
        }}.toString();
    }
    // Edit account by id
    public String getAccountById() {
        return new SQL() {{
            SELECT("*");
            FROM("facebook_accounts");
            WHERE("id = #{id}");
        }}.toString();  
    }

    // Update account by id
    public String UpdateAccountById() {
        return new SQL() {{
            UPDATE("facebook_accounts");
            SET("user_id = #{fbAccount.userId}");
            SET("facebook_user_id = #{fbAccount.facebookUserId}");
            SET("facebook_name = #{fbAccount.facebookName}");
            SET("email = #{fbAccount.email}");
            SET("status = #{fbAccount.status}");
            WHERE("id = #{fbAccount.id}");
        }}.toString();
    }

    // Delete account by id
    public String DeleteAccountById() {
        return new SQL() {{
            DELETE_FROM("facebook_accounts");
            WHERE("id = #{id}");
        }}.toString();
    }
}
