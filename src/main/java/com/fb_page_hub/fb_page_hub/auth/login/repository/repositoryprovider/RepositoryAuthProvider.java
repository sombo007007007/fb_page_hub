package com.fb_page_hub.fb_page_hub.auth.login.repository.repositoryprovider;

import org.apache.ibatis.jdbc.SQL;

public class RepositoryAuthProvider {

    public String BuildSelectByUsername() {

        return new SQL() {{
            
            SELECT(
                "id",
                "username",
                "email",
                "password_hash",
                "full_name",
                "role",
                "status",
                "created_at",
                "updated_at"
            );

            FROM("users");

            WHERE("username = #{username}");

        }}.toString();
    }
}