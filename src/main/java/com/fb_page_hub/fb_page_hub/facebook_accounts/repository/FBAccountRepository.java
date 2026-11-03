package com.fb_page_hub.fb_page_hub.facebook_accounts.repository;

import java.util.List;

import org.apache.ibatis.annotations.InsertProvider;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.SelectProvider;
import org.apache.ibatis.annotations.UpdateProvider;
import org.springframework.stereotype.Repository;

import com.fb_page_hub.fb_page_hub.facebook_accounts.models.FBAccouttModels;
import com.fb_page_hub.fb_page_hub.facebook_accounts.repository.provider.FBAccountProvider;

@Repository 
@Mapper 
public interface FBAccountRepository {
    //Select all accounts
    @SelectProvider (type = FBAccountProvider.class, method = "getAllAccounts")
    List<FBAccouttModels> getAllAccounts();
    
    // Insert all accounts
    @InsertProvider (type = FBAccountProvider.class, method = "InsertAllAccounts")
    void Create(@Param("fbAccount") FBAccouttModels fbAccouttModels);

    //Edit account by id
    @SelectProvider (type = FBAccountProvider.class, method = "getAccountById")
    FBAccouttModels getAccountById(@Param("id") Long id);

    // Update account by id
    @UpdateProvider (type = FBAccountProvider.class, method = "UpdateAccountById")
    void Update(@Param("fbAccount") FBAccouttModels fbAccouttModels);

    // Delete account by id
    @UpdateProvider (type = FBAccountProvider.class, method = "DeleteAccountById")
    void Delete(@Param("id") Long id);  
}
