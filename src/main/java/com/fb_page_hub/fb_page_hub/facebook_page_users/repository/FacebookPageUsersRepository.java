package com.fb_page_hub.fb_page_hub.facebook_page_users.repository;

import java.util.List;

import org.apache.ibatis.annotations.DeleteProvider;
import org.apache.ibatis.annotations.InsertProvider;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.SelectProvider;
import org.apache.ibatis.annotations.UpdateProvider;
import org.springframework.stereotype.Repository;

import com.fb_page_hub.fb_page_hub.facebook_page_users.models.FacebookPageUsers;
import com.fb_page_hub.fb_page_hub.facebook_page_users.repository.provider.FacebookPageUsersProvider;

@Mapper 
@Repository 
public interface FacebookPageUsersRepository {
// ===================================================================
// ================ Start FacebookPageUsersRepository ================
// ===================================================================

// =============== Index FacebookPageUsersRepository =================
@SelectProvider (type = FacebookPageUsersProvider.class, method = "BuildIndexFacebookPageUsersProvider")
List<FacebookPageUsers> SeletedData();

// ============== Create FacebookPageUsersRepository =================
@InsertProvider (type = FacebookPageUsersProvider.class, method = "BuildInsertFacebookPageUsersProvider")
void CreateFBPU(@Param ("CFBPU") FacebookPageUsers facebookPageUsers);

// ============== Edit FacebookPageUsersRepository =====================
@SelectProvider (type = FacebookPageUsersProvider.class, method = "BuildEditFacebookPageUsersProvider")
FacebookPageUsers GetFBPUById(@Param ("id") Long id);

// ============== Update FacebookPageUsersRepository =================
@UpdateProvider (type = FacebookPageUsersProvider.class, method = "BuildUpdateFacebookPageUserProvider")
void UpdateFBPU(@Param ("UFBPU") FacebookPageUsers facebookPageUsers);

// ============= Deleted FacebookPageUsersRepository =================
@DeleteProvider (type = FacebookPageUsersProvider.class, method = "BuildDeletedFacebookPageUserProvider")
void DeleteFBPU(@Param ("id") Long id);
// ===================================================================
// ================= End FacebookPageUsersRepository =================
// ===================================================================

}
