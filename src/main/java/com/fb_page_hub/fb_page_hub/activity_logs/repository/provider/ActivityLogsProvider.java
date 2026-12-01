package com.fb_page_hub.fb_page_hub.activity_logs.repository.provider;

import org.apache.ibatis.jdbc.SQL;


public class ActivityLogsProvider {

    // ==============================================================
    // ================== Start ActivityLogsProvider ================
    // ==============================================================

    // ================== Index ActivityLogsProvider ================
    public String BuildIndexActivityLogsQueryProvider() {
        return new SQL() {{
            SELECT("*");
            FROM("activity_logs");
        }}.toString();
    }

    // ================== Create ActivityLogsProvider ===============
    public String BuildCreateActivityLogsProvider() {
        return new SQL() {{
            INSERT_INTO("activity_logs");
            VALUES("user_id", "#{CAL.userId}");
            VALUES("entity_id", "#{CAL.entityId}");
            VALUES("entity_type", "#{CAL.entityType}");
            VALUES("description", "#{CAL.description}");
            VALUES("ip_address", "#{CAL.ipAddress}");
            VALUES("action", "#{CAL.action}");
        }}.toString();
    }

    // ================== Edit ActivityLogsProvider =================
    public String BuildEditActivityLogsProvider() {
        return new SQL() {{
            SELECT("*");
            FROM("activity_logs");
            WHERE("id = #{id}");
        }}.toString();
    }

    // ================== Update ActivityLogsProvider ===============
    public String BuildUpdateActivityLogsProvider() {
        return new SQL() {{
            UPDATE("activity_logs");
            SET("user_id = #{UAL.userId}"); 
            SET("entity_id = #{UAL.entityId}");
            SET("entity_type = #{UAL.entityType}");
            SET("description = #{UAL.description}");
            SET("ip_address = #{UAL.ipAddress}");
            SET("action = #{UAL.action}");
            WHERE("id = #{UAL.id}");
        }}.toString();
    }

    // ================== Deleted ActivityLogsProvider ==============
    public String BuildDeleteActivityLogsProvider() {
        return new SQL() {{     
            DELETE_FROM("activity_logs");
            WHERE("id = #{id}");
        }}.toString();
    }

    // ==============================================================
    // ================== End ActivityLogsProvider ==================
    // ==============================================================   

}
