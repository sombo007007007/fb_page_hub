package com.fb_page_hub.fb_page_hub.facebook_comments.services.serviceImpl;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.fb_page_hub.fb_page_hub.facebook_comments.models.FacebookCommentsModels;
import com.fb_page_hub.fb_page_hub.facebook_comments.repository.FacebookCommentsRepository;
import com.fb_page_hub.fb_page_hub.facebook_comments.services.FacebookCommentsServices;

import lombok.RequiredArgsConstructor;

@Service 
@RequiredArgsConstructor 
public class FacebookCommentsServiceImpl implements FacebookCommentsServices{
    // ======================================================================
    // ==================== FacebookCommentServiceImpl start ================
    // ======================================================================

    // ==================== Call Fucntion FacebookCommentRepository =========
    private final FacebookCommentsRepository facebookCommentsRepository;

    @Override
    public List<FacebookCommentsModels> SeletIndexFacebookAll() {
        return facebookCommentsRepository.SeletIndexFacebookAll();
    }

    @Override
    public void CreateFCM(
        Long postId, 
        Long facebookCommentId, 
        Long facebookUserId, 
        Long parentCommentId,
        String authorName, 
        String message, 
        Boolean status) {

        try {
            FacebookCommentsModels fbcm = new FacebookCommentsModels();
            fbcm.setPostId(postId);
            fbcm.setFacebookCommentId(facebookCommentId);
            fbcm.setFacebookUserId(facebookUserId);
            fbcm.setParentCommentId(parentCommentId);
            fbcm.setAuthorName(authorName);
            fbcm.setMessage(message);
            fbcm.setStatus(status);

            int row = facebookCommentsRepository.CreateFCM(fbcm);

            if (row == 0) {
                throw new ResponseStatusException(
                    HttpStatus.INTERNAL_SERVER_ERROR,"Failed to create scheduled post   "
                );
                   
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        
    }


    @Override
    public FacebookCommentsModels getFCM(Long id) {
        return facebookCommentsRepository.getFCM(id);
    }

    @Override
    public void updateFC(
        Long id, 
        Long postId, 
        Long facebookCommentId, 
        Long facebookUserId, 
        Long parentCommentId,
        String authorName, 
        String message, 
        Boolean status) {
        
        try {

            FacebookCommentsModels UFBCM = new FacebookCommentsModels();
            UFBCM.setId(id);
            UFBCM.setPostId(postId);
            UFBCM.setFacebookCommentId(facebookCommentId);
            UFBCM.setFacebookUserId(facebookUserId);
            UFBCM.setParentCommentId(parentCommentId);
            UFBCM.setAuthorName(authorName);
            UFBCM.setMessage(message);
            UFBCM.setStatus(status);

            int row = facebookCommentsRepository.updateFC(UFBCM);

            if (row == 0 ) {
                throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND, "Failed to Update Facebook Comments"
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        
    }

    @Override
    public void DeletedFC(Long id) {
        try {
            facebookCommentsRepository.DeletedFC(id);
        } catch (Exception e) {
            e.printStackTrace();
        }
        
    }

    // =============================================================
    // ================== FacebookCommentServiceImpl end ===========
    // =============================================================

}
