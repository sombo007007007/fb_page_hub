package com.fb_page_hub.fb_page_hub.facebook_page_users.service.serviceImpl;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.fb_page_hub.fb_page_hub.facebook_page_users.models.FacebookPageUsers;
import com.fb_page_hub.fb_page_hub.facebook_page_users.repository.FacebookPageUsersRepository;
import com.fb_page_hub.fb_page_hub.facebook_page_users.service.FacebookPageUserService;

import lombok.RequiredArgsConstructor;

@Service 
@RequiredArgsConstructor 
public class FacebookPageUserServiceImpl implements FacebookPageUserService {

    // =============== Call Function FacebookPageUserRepository

    private final FacebookPageUsersRepository facebookPageUsersRepository;

    @Override
    public List<FacebookPageUsers> SeletedData() {
        return facebookPageUsersRepository.SeletedData();
    }

    @Override
    public void CreateFBPU(
        Long pageId, 
        Long userId, 
        String permission) {
            try{
                FacebookPageUsers FBPU = new FacebookPageUsers();
                FBPU.setPageId(pageId);
                FBPU.setUserId(userId);
                FBPU.setPermission(permission); 
                int row = facebookPageUsersRepository.CreateFBPU(FBPU);
                if (row == 0) {
                    throw new ResponseStatusException(
                        HttpStatus.INTERNAL_SERVER_ERROR, "Failed Create FacebookPageUsers"
                    );
                    
                }
            }catch(Exception e){
                e.printStackTrace();
            }
    }


    @Override
    public FacebookPageUsers GetFBPUById(Long id) {
        return facebookPageUsersRepository.GetFBPUById(id);
    }

    @Override
    public void UpdateFBPU(Long id, Long pageId, Long userId, String permission) {
        try{
            FacebookPageUsers UFBPU = new FacebookPageUsers();
            UFBPU.setId(id);
            UFBPU.setPageId(pageId);
            UFBPU.setUserId(userId);
            UFBPU.getPermission();

            int row = facebookPageUsersRepository.UpdateFBPU(UFBPU);

            if (row == 0) {
                throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND, "Failed Update FacebookPageUsers"
                );
            }
        }catch(Exception e){
            e.printStackTrace();
        }
        
    }
    @Override
    public void DeleteFBPU(Long id) {
        try{
            facebookPageUsersRepository.DeleteFBPU(id);
        }catch(Exception e){
            e.printStackTrace();
        }
        
    }

}
