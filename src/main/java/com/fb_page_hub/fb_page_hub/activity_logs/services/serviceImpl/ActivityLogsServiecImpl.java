package com.fb_page_hub.fb_page_hub.activity_logs.services.serviceImpl;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.fb_page_hub.fb_page_hub.activity_logs.models.ActivityLogsModels;
import com.fb_page_hub.fb_page_hub.activity_logs.repository.ActivityLogsRepostory;
import com.fb_page_hub.fb_page_hub.activity_logs.services.ActivityLogsService;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor  
public class ActivityLogsServiecImpl implements ActivityLogsService{

     // =============== Call Functions Repository ==============
     private final ActivityLogsRepostory activityLogsRepostory;

     
    @Override
    public List<ActivityLogsModels> SelectDataAll() {
        return activityLogsRepostory.SelectDataAll();
    }

    @Override
    public void CreateAL(
        Long userId, 
        Long entityId, 
        String entityType, 
        String description, 
        String ipAddress,
        Boolean action) {
        // TODO Auto-generated method 
        try {
            ActivityLogsModels CAL = new ActivityLogsModels();
            CAL.setUserId(userId);
            CAL.setEntityId(entityId);
            CAL.setEntityType(entityType);
            CAL.setDescription(description);
            CAL.setIpAddress(ipAddress);
            CAL.setAction(action);

            int row =activityLogsRepostory.CreateAL(CAL);
            if (row == 0) {
                throw new ResponseStatusException(
                    HttpStatus.INTERNAL_SERVER_ERROR, "Failed to create activity log");
            }
            
        } catch (Exception e) {
            // Handle the exception here
            e.printStackTrace();
        }
        
    }

    @Override
    public ActivityLogsModels GetALByID(Long id) {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public void UpdateAL(Long userId, Long entityId, String entityType, String description, String ipAddress,
            Boolean action) {
        // TODO Auto-generated method stub
        
    }

    @Override
    public void DeletetAL(Long id) {
        // TODO Auto-generated method stub
        try {
            activityLogsRepostory.DeletetAL(id);
        } catch (Exception e) {
            // Handle the exception here
            e.printStackTrace();
        }
        
    }


}
