package com.fb_page_hub.fb_page_hub.facebook_comments.services;

import java.util.List;

import com.fb_page_hub.fb_page_hub.facebook_comments.models.FacebookCommentsModels;

public interface FacebookCommentsServices {
// ============================================================
// ================= FacebookCommentsServices start ===========
// ============================================================

// ================ Logic Index FacebookComment =============== 
List<FacebookCommentsModels>SeletIndexFacebookAll();

// ================ Logic Create Facebook Comment =============
void CreateFCM(
  Long postId,
  Long facebookCommentId,
  Long facebookUserId,
  Long parentCommentId,
  String authorName,
  String message,
  Boolean status
);
// =============== Logic Edits FacebookComment ==================
FacebookCommentsModels getFCM(Long id);

// =============== Logic Update FacebookComment =================
void updateFC(
  Long id,
  Long postId,
  Long facebookCommentId,
  Long facebookUserId,
  Long parentCommentId,
  String authorName,
  String message,
  Boolean status
);

// ==============Logic Deleted FacebookComment ==================
void DeletedFC(Long id);

// ============================================================
// ================= FacebookCommentsServices end =============
// ============================================================
}
