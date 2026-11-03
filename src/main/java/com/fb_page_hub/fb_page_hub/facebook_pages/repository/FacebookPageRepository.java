package com.fb_page_hub.fb_page_hub.facebook_pages.repository;

import java.util.List;

import org.apache.ibatis.annotations.DeleteProvider;
import org.apache.ibatis.annotations.InsertProvider;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.SelectProvider;
import org.apache.ibatis.annotations.UpdateProvider;
import org.springframework.stereotype.Repository;

import com.fb_page_hub.fb_page_hub.facebook_pages.models.FacebooPageModel;
import com.fb_page_hub.fb_page_hub.facebook_pages.repository.provider.FacebookPageRepositoryProvider;

@Repository 
@Mapper 
public interface FacebookPageRepository {
  // ====================================
  //Logic FacebookPage Repository Start
  // ====================================

   // Index Facebook Page
   @SelectProvider (type = FacebookPageRepositoryProvider.class, method = "BuildIndexFacebookPage")
   List<FacebooPageModel>getFacebookPageAll();

   // Create Facebook Page
   @InsertProvider (type = FacebookPageRepositoryProvider.class, method = "BuildCreateFacebookPage")
   void CreateFbpage(@Param ("CFP") FacebooPageModel CBP);

   // Edit Facebook Page
   @SelectProvider (type = FacebookPageRepositoryProvider.class, method = "BuildEditsFacebookPage")
   FacebooPageModel GetFacebookPageBy(@Param ("id") Long id);

   //Update Facebook Page
   @UpdateProvider (type = FacebookPageRepositoryProvider.class, method = "BuildUpdateFacebookPage")
   void UpdateFbPage(@Param ("UFP") FacebooPageModel UFP);

   //Deletet Facebook Page
   @DeleteProvider (type = FacebookPageRepositoryProvider.class, method = "BuildDeleteFacebookPage")
   void DeletedFbPage(@Param ("id") Long id);
   
  // ====================================
  // Logic Facebook Repository end
  // ====================================
}
