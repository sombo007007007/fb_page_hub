package com.fb_page_hub.fb_page_hub.facebook_comments.repository;
import java.util.List;

import org.apache.ibatis.annotations.DeleteProvider;
import org.apache.ibatis.annotations.InsertProvider;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.SelectProvider;
import org.apache.ibatis.annotations.UpdateProvider;
import org.springframework.stereotype.Repository;

import com.fb_page_hub.fb_page_hub.facebook_comments.models.FacebookCommentsModels;
import com.fb_page_hub.fb_page_hub.facebook_comments.repository.provider.FacebookCommentsProvider;

@Repository 
@Mapper 
public interface FacebookCommentsRepository {
// ==========================================================
// ============== FacebookCommentsRepository start ==========
// ==========================================================

// ============== Index FacebookCommentsRepository ==========
@SelectProvider (type = FacebookCommentsProvider.class, method = "BuildIndexFacebookComment")
List<FacebookCommentsModels>SeletIndexFacebookAll();

// ============= Create FacebookCommentsRepository ==========
@InsertProvider (type = FacebookCommentsProvider.class, method = "BuildCreateFacebookComment")
int CreateFCM(@Param ("FC") FacebookCommentsModels facebookCommentsModels);

// ============ Edit FacebookCommentsRepository =============
@SelectProvider (type = FacebookCommentsProvider.class, method = "BuildEditFacebookComment")
FacebookCommentsModels getFCM(@Param ("id") Long id);

// ============ Update FacebookCommentRepository =============
@UpdateProvider (type = FacebookCommentsProvider.class, method = "BuildUFBC")
int updateFC(@Param ("UFC") FacebookCommentsModels facebookCommentsModels);

// ============ Deleted FacebookCommentsRepository ===========
@DeleteProvider (type = FacebookCommentsProvider.class, method = "BuildDFBC")
void DeletedFC(@Param ("id") Long id);

// =========================================================
// ============= FacebookCommentsRepository end ============
// =========================================================
}
