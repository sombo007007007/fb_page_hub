package com.fb_page_hub.fb_page_hub.facebook_pages.services.ServiceImpl;


import java.util.List;

import org.jspecify.annotations.Nullable;
import org.springframework.stereotype.Service;

import com.fb_page_hub.fb_page_hub.facebook_pages.models.FacebooPageModel;
import com.fb_page_hub.fb_page_hub.facebook_pages.repository.FacebookPageRepository;
import com.fb_page_hub.fb_page_hub.facebook_pages.services.FacebookPageService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor  
public class FacebookPageServiecImpl implements FacebookPageService {

    // ====================================
    // Logic Facebook Page Start
    // ====================================

    // Call Repository Facebook Page
    private final FacebookPageRepository facebookPageRepository;
    

    @Override
    public List<FacebooPageModel> getFacebookPageAll() {

        // TODO Auto-generated method stub
        return facebookPageRepository.getFacebookPageAll();
    }

    // ===============Create Facebook Page serviceimpl================
    @Override
    public void CreateFbpage(
        Long facebookAccountId, 
        Long pageAccessTokenId, 
        String facebookPageId, 
        String pageName,
        String username, 
        String category, 
        String profilePictureUrl, 
        Boolean status) {
        // TODO Auto-generated method stub
        try{
            FacebooPageModel facebookPage = new FacebooPageModel();
            facebookPage.setFacebookAccountId(facebookAccountId);
            facebookPage.setPageAccessTokenId(pageAccessTokenId);
            facebookPage.setFacebookPageId(facebookPageId);
            facebookPage.setPageName(pageName);
            facebookPage.setUsername(username);
            facebookPage.setCategory(category);
            facebookPage.setProfilePictureUrl(profilePictureUrl);
            facebookPage.setStatus(status);

            facebookPageRepository.CreateFbpage(facebookPage);
        }catch (Exception e){
            e.printStackTrace();
        }
        
    }

     
    // ===========Edit Facebook Page serviceimpl================
    @Override
    public FacebooPageModel GetFacebookPageBy(Long id) {
        // TODO Auto-genstuberated method 
        return facebookPageRepository.GetFacebookPageBy(id);
    }

    // ===========update Facebook Page serviceimpl================
    @Override
    public void UpdateFbPage(
        Long id, 
        Long facebookAccountId, 
        Long pageAccessTokenId, 
        String facebookPageId,
        String pageName,
        String username, 
        String category, 
        String profilePictureUrl, 
        Boolean status) {
        // TODO Auto-generated method stub

        try{
            FacebooPageModel updfFacebookPage = new FacebooPageModel();
            updfFacebookPage.setId(id);
            updfFacebookPage.setFacebookAccountId(facebookAccountId);
            updfFacebookPage.setPageAccessTokenId(pageAccessTokenId);
            updfFacebookPage.setFacebookPageId(facebookPageId);
            updfFacebookPage.setPageName(pageName);
            updfFacebookPage.setUsername(username);
            updfFacebookPage.setCategory(category);
            updfFacebookPage.setProfilePictureUrl(profilePictureUrl);
            updfFacebookPage.setStatus(status);

            facebookPageRepository.UpdateFbPage(updfFacebookPage);
        }catch (Exception e){
            e.printStackTrace();
        }
        
    }

    // ===========Delete Facebook Page serviceimpl================
    @Override
    public void DeletedFbPage(Long id) {
        // TODO Auto-generated method stub
        try{
            facebookPageRepository.DeletedFbPage(id);
        }catch (Exception e){
            e.printStackTrace();
        }
        
    }
    // ====================================
    // Logic Facebook Page End
    // ====================================

}
