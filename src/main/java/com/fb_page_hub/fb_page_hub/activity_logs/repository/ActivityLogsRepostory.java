package com.fb_page_hub.fb_page_hub.activity_logs.repository;

import java.util.List;

import org.apache.ibatis.annotations.InsertProvider;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.SelectProvider;

import com.fb_page_hub.fb_page_hub.activity_logs.models.ActivityLogsModels;
import com.fb_page_hub.fb_page_hub.activity_logs.repository.provider.ActivityLogsProvider;

@Mapper 
public interface ActivityLogsRepostory {
    // ==============================================================
    // ================== Start ActivityLogsRepository ==============
    // ==============================================================

    // ================== Index ActivityLogsRepository ==============
    @SelectProvider (type = ActivityLogsProvider.class, method =  "BuildIndexActivityLogsQueryProvider")
    List<ActivityLogsModels> SelectDataAll();

    // ================== Create ActivityLogsRepository ==============
    @InsertProvider (type = ActivityLogsProvider.class, method =  "BuildCreateActivityLogsProvider")
    int CreateAL(@Param ("CAL") ActivityLogsModels CAL);

    // ================== Edit ActivityLogsRepository ================
    @SelectProvider (type = ActivityLogsProvider.class, method =  "BuildEditActivityLogsProvider")
    ActivityLogsModels GetALByID(@Param ("id") Long id);

    // ================== Update ActivityLogsRepository ==============
    @InsertProvider (type = ActivityLogsProvider.class, method =  "BuildUpdateActivityLogsProvider")
    void UpdateAL(@Param ("UAL") ActivityLogsModels UAL);   

    // ================== Deleted ActivityLogsRepository ==============
    @InsertProvider (type = ActivityLogsProvider.class, method =  "BuildDeleteActivityLogsProvider")
    void DeletetAL(@Param ("id") Long id);

    // ==============================================================
    // ================== End ActivityLogsRepository ================
    // ==============================================================

}
