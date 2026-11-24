package com.fb_page_hub.fb_page_hub.scheduled_posts.services.serviceImpl;
import java.time.LocalDate;
import java.util.List;
import org.springframework.stereotype.Service;
import com.fb_page_hub.fb_page_hub.scheduled_posts.models.ScheduledPostsModels;
import com.fb_page_hub.fb_page_hub.scheduled_posts.repository.ScheduledPostsRepository;
import com.fb_page_hub.fb_page_hub.scheduled_posts.services.ScheduledPostsService;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import lombok.RequiredArgsConstructor;


@Service
@RequiredArgsConstructor  
public class ScheduledPostsServiceImpl implements ScheduledPostsService {

    // ================================
    // Service start
    // ================================

    // ============== Call Scheduled Post Repository================
    private final ScheduledPostsRepository scheduledPostsRepository;

    // ===============Index Scheduled Post================
    @Override
    public List<ScheduledPostsModels> getAllScheduledPosts() {
        // TODO Auto-generated method stub
        return scheduledPostsRepository.getAllScheduledPosts();
    }

    // ==============Create Scheduled Post================
    @Override 
    public void CreateScheduledPost(
        Long pageId,
        Long facebookPostId,
        Long createdBy,
        String message,
        String mediaUrl,
        LocalDate scheduledAt,
        LocalDate publishedAt,
        Boolean status,
        String errorMessage) {
        try {
            ScheduledPostsModels scheduledPostsModels = new ScheduledPostsModels();
            scheduledPostsModels.setPageId(pageId);
            scheduledPostsModels.setFacebookPostId(facebookPostId);
            scheduledPostsModels.setCreatedBy(createdBy);
            scheduledPostsModels.setMessage(message);
            scheduledPostsModels.setMediaUrl(mediaUrl);
            scheduledPostsModels.setScheduledAt(scheduledAt);
            scheduledPostsModels.setPublishedAt(publishedAt);
            scheduledPostsModels.setStatus(status);
            scheduledPostsModels.setErrorMessage(errorMessage);

            int row = scheduledPostsRepository.CreateScheduledPost(scheduledPostsModels);
            if(row == 0){
               throw new ResponseStatusException(
                HttpStatus.INTERNAL_SERVER_ERROR, "Failed to create scheduled post"
               );
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
     
    //=============Edit Scheduled Post================
    @Override
    public ScheduledPostsModels getScheduledPostById(Long id) {
        // TODO Auto-generated method stub
        return  scheduledPostsRepository.getScheduledPostById(id);
    }
     
    // ============Update Scheduled Post================
    @Override
    public void updateScheduledPost(
        Long id, 
        Long pageId, 
        Long facebookPostId, 
        Long createdBy,
        String message, 
        String mediaUrl, 
        LocalDate scheduledAt,
        LocalDate publishedAt, 
        Boolean status, 
        String errorMessage) {

        try {
            ScheduledPostsModels USPM = new ScheduledPostsModels();

            USPM.setId(id);
            USPM.setPageId(pageId);
            USPM.setFacebookPostId(facebookPostId);
            USPM.setCreatedBy(createdBy);
            USPM.setMessage(errorMessage);
            USPM.setMediaUrl(mediaUrl);
            USPM.setScheduledAt(scheduledAt);
            USPM.setPublishedAt(publishedAt);
            USPM.setStatus(status);
            USPM.setErrorMessage(errorMessage);

            int row = scheduledPostsRepository.updateScheduledPost(USPM);

            if (row == 0 ) {
                throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND, "Scheduled Post id" + id + "not found"
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ============Delete Scheduled Post================
    @Override
    public void deleteScheduledPostById(Long id) {
        try {
            scheduledPostsRepository.deleteScheduledPost(id);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
     
    // ================================
    // Service End
    // ================================

}
