package com.fb_page_hub.fb_page_hub.auth.login.service;

import com.fb_page_hub.fb_page_hub.auth.login.model.LoginResponse;

public interface AuthServices {
   LoginResponse login(

      String username,
      String passwordHash
      
   );
}
