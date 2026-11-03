package com.fb_page_hub.fb_page_hub.facebook_accounts.service.seviceImpl;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.fb_page_hub.fb_page_hub.facebook_accounts.models.FBAccouttModels;
import com.fb_page_hub.fb_page_hub.facebook_accounts.repository.FBAccountRepository;
import com.fb_page_hub.fb_page_hub.facebook_accounts.service.FBAccountService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor  
public class FBAccountServiceImpl implements FBAccountService {
    private final FBAccountRepository fbAccountRepository;

    // Get all accounts
    @Override
    public List<FBAccouttModels> getAllAccounts() {
       
        return fbAccountRepository.getAllAccounts();
    }

    //create account and conncetion facebook
    @Override
    @Transactional
    public void createAccount(
            Long userId, 
            Long facebookUserId, 
            String facebookName, 
            String email, 
            String status) {
        // TODO Auto-generated method stub

        try {
            FBAccouttModels fbAccount = new FBAccouttModels();
            fbAccount.setUserId(userId);
            fbAccount.setFacebookUserId(facebookUserId);
            fbAccount.setFacebookName(facebookName);
            fbAccount.setEmail(email);
            fbAccount.setStatus(Boolean.valueOf(status));
            fbAccountRepository.Create(fbAccount);
        } catch (Exception e) {
            // Handle the exception appropriately
            e.printStackTrace();
        }   
        
    }

// Edit account by id
    @Override
    public FBAccouttModels getAccountById(Long id) {
        // TODO Auto-generated method stub
        return fbAccountRepository.getAccountById(id);
    }
// Update account by id
    @Override
    public void updateAccount(
        Long id, 
        Long userId, 
        Long facebookUserId, 
        String facebookName, 
        String email,
        String status) {
        // TODO Auto-generated method stub

        try {
            FBAccouttModels fbAccount = new FBAccouttModels();
            fbAccount.setId(id);
            fbAccount.setUserId(userId);
            fbAccount.setFacebookUserId(facebookUserId);
            fbAccount.setFacebookName(facebookName);
            fbAccount.setEmail(email);
            fbAccount.setStatus(Boolean.valueOf(status));
            fbAccountRepository.Update(fbAccount);
        } catch (Exception e) {
            // Handle the exception appropriately
            e.printStackTrace();
        }
        
    }

    // Delete account by id
    @Override
    public void deleteAccount(Long id) {
        // TODO Auto-generated method stub
        try {
            fbAccountRepository.Delete(id);
        } catch (Exception e) {
            // Handle the exception appropriately
            e.printStackTrace();
        }
        
    }

}
